#!/usr/bin/env bash
set -euo pipefail

ROOT_DIR="$(cd "$(dirname "${BASH_SOURCE[0]}")" && pwd)"
DEFAULT_LOG_DIR="${ROOT_DIR}/logs"
LOG_DIR="${LOG_DIR:-${DEFAULT_LOG_DIR}}"
mkdir -p "${LOG_DIR}"

SERVICES_ORDER=(
  "itinerary-service"
  "tourism-core-service"
  "api-gateway"
)

declare -A SERVICE_PORTS=(
  ["itinerary-service"]=8082
  ["tourism-core-service"]=8081
  ["api-gateway"]=8080
)

declare -A PIDS=()

usage() {
  cat <<'EOF'
Usage: start-services.sh [--help]

Launches the itinerary-service, tourism-core-service, and api-gateway Spring Boot applications.

Options:
  --help   Show this help message and exit.

Environment variables:
  MVN_ARGS        Extra arguments to pass to each mvn invocation (e.g. "-Dspring-boot.run.profiles=dev").
  LOG_DIR         Override the directory where service logs are written (default: ./logs relative to script).
  JAVA_OPTS_*     Set per-service JVM flags (e.g. JAVA_OPTS_API_GATEWAY="-Xmx768m").

Press Ctrl+C to stop all services. Logs for each service are written to LOG_DIR/<service>.log.
EOF
}

if [[ "${1:-}" == "--help" ]]; then
  usage
  exit 0
fi

if ! command -v mvn >/dev/null 2>&1; then
  echo "Error: Maven (mvn) command not found in PATH." >&2
  exit 1
fi

check_mongo() {
  if command -v nc >/dev/null 2>&1; then
    if ! nc -z localhost 27017 >/dev/null 2>&1; then
      echo "Warning: MongoDB is not reachable at mongodb://localhost:27017. Start MongoDB before launching the services." >&2
    fi
  else
    echo "Note: Skipping MongoDB availability check because 'nc' is not installed." >&2
  fi
}

check_port() {
  local service="$1"
  local port="$2"
  if command -v lsof >/dev/null 2>&1; then
    if lsof -iTCP:"${port}" -sTCP:LISTEN >/dev/null 2>&1; then
      echo "Warning: Port ${port} is already in use. ${service} may fail to start." >&2
    fi
  fi
}

resolve_java_opts() {
  local service="$1"
  local env_key
  env_key="JAVA_OPTS_$(echo "${service}" | tr '[:lower:]-' '[:upper:]_')"
  printf '%s' "${!env_key-}"
}

start_service() {
  local service="$1"
  local service_dir="${ROOT_DIR}/${service}"
  local log_file="${LOG_DIR}/${service}.log"
  local port="${SERVICE_PORTS["${service}"]:-}"
  local java_opts

  if [[ ! -f "${service_dir}/pom.xml" ]]; then
    echo "Error: Could not find pom.xml for ${service} in ${service_dir}." >&2
    exit 1
  fi

  java_opts="$(resolve_java_opts "${service}")"

  if [[ -n "${port}" ]]; then
    check_port "${service}" "${port}"
  fi

  echo ">>> Starting ${service} ${port:+(port ${port})}..."
  (
    cd "${service_dir}"
    if [[ -n "${java_opts}" ]]; then
      mvn ${MVN_ARGS:-} spring-boot:run -Dspring-boot.run.jvmArguments="${java_opts}"
    else
      mvn ${MVN_ARGS:-} spring-boot:run
    fi
  ) >>"${log_file}" 2>&1 &

  local pid=$!
  PIDS["${service}"]="${pid}"
  echo "    ${service} started with PID ${pid}. Logs: ${log_file}"
}

cleanup() {
  if (( ${#PIDS[@]} == 0 )); then
    return
  fi
  echo -e "\nShutting down services..."
  for service in "${SERVICES_ORDER[@]}"; do
    local pid="${PIDS["${service}"]-}"
    if [[ -n "${pid}" ]] && kill -0 "${pid}" >/dev/null 2>&1; then
      echo " - ${service} (PID ${pid})"
      kill "${pid}" >/dev/null 2>&1 || true
    fi
  done
  wait
}

monitor_services() {
  while true; do
    for service in "${SERVICES_ORDER[@]}"; do
      local pid="${PIDS["${service}"]-}"
      if [[ -n "${pid}" ]] && ! kill -0 "${pid}" >/dev/null 2>&1; then
        wait "${pid}" || true
        echo "Service ${service} has stopped. Check ${LOG_DIR}/${service}.log for details." >&2
        exit 1
      fi
    done
    sleep 2
  done
}

trap cleanup EXIT
trap 'echo -e "\nInterrupt received."; exit 0' INT TERM

check_mongo

echo "Logs directory: ${LOG_DIR}"
for service in "${SERVICES_ORDER[@]}"; do
  start_service "${service}"
  sleep 1
done

echo "All services started. Press Ctrl+C to stop them."
monitor_services
