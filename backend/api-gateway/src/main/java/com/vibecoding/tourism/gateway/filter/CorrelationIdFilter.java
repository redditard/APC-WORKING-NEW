package com.vibecoding.tourism.gateway.filter;

import java.util.UUID;

import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.http.HttpHeaders;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

@Component
public class CorrelationIdFilter implements GlobalFilter, Ordered {

    public static final String CORRELATION_ID_HEADER = "X-Correlation-Id";

    @Override
    public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
        ServerHttpRequest request = exchange.getRequest();
        HttpHeaders headers = request.getHeaders();
    String correlationId = headers.getFirst(CORRELATION_ID_HEADER);
    String resolvedCorrelationId = StringUtils.hasText(correlationId) ? correlationId : UUID.randomUUID().toString();

    ServerWebExchange toUse = exchange;
    if (! StringUtils.hasText(correlationId)) {
        toUse = exchange.mutate()
            .request(builder -> builder.headers(httpHeaders -> httpHeaders.set(CORRELATION_ID_HEADER, resolvedCorrelationId)))
            .build();
    }

    toUse.getResponse().getHeaders().set(CORRELATION_ID_HEADER, resolvedCorrelationId);
    return chain.filter(toUse);
    }

    @Override
    public int getOrder() {
        return Ordered.HIGHEST_PRECEDENCE;
    }
}
