package com.vibecoding.tourism.gateway;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.route.RouteDefinition;
import org.springframework.cloud.gateway.route.RouteDefinitionLocator;
import org.springframework.http.HttpHeaders;
import org.springframework.mock.http.server.reactive.MockServerHttpRequest;
import org.springframework.mock.web.server.MockServerWebExchange;
import org.springframework.web.server.ServerWebExchange;

import com.vibecoding.tourism.gateway.filter.CorrelationIdFilter;

import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

@SpringBootTest
class ApiGatewayApplicationTests {

    @Autowired
    private RouteDefinitionLocator routeDefinitionLocator;

    @Autowired
    private CorrelationIdFilter correlationIdFilter;

    @Test
    void contextLoadsAndRoutesConfigured() {
        StepVerifier.create(routeDefinitionLocator.getRouteDefinitions().collectList())
                .assertNext(routes -> {
            assertThat(routes)
                .extracting(RouteDefinition::getId)
                .containsExactlyInAnyOrder("itinerary-service", "core-service");

            Map<String, String> uriById = routes.stream()
                .collect(Collectors.toMap(RouteDefinition::getId, route -> route.getUri().toString()));

            assertThat(uriById)
                .containsEntry("itinerary-service", "http://localhost:8082")
                .containsEntry("core-service", "http://localhost:8081");
                })
                .verifyComplete();
    }

    @Test
    void correlationFilterAddsHeaderWhenMissing() {
        MockServerHttpRequest request = MockServerHttpRequest.get("/api/tours").build();
        MockServerWebExchange exchange = MockServerWebExchange.from(request);

        AtomicReference<ServerWebExchange> captured = new AtomicReference<>();
        GatewayFilterChain chain = exchangeToFilter -> {
            captured.set(exchangeToFilter);
            return Mono.empty();
        };

        StepVerifier.create(correlationIdFilter.filter(exchange, chain))
                .verifyComplete();

        ServerWebExchange mutatedExchange = captured.get();
        assertThat(mutatedExchange).isNotNull();
        String correlationId = mutatedExchange.getRequest().getHeaders().getFirst(CorrelationIdFilter.CORRELATION_ID_HEADER);
        assertThat(correlationId).isNotBlank();
        assertThat(mutatedExchange.getResponse().getHeaders().getFirst(CorrelationIdFilter.CORRELATION_ID_HEADER))
                .isEqualTo(correlationId);
    }

    @Test
    void correlationFilterPreservesExistingHeader() {
    String existingCorrelationId = "existing-id";
    MockServerHttpRequest request = MockServerHttpRequest.get("/api/tours")
        .header(CorrelationIdFilter.CORRELATION_ID_HEADER, existingCorrelationId)
        .build();
    MockServerWebExchange exchange = MockServerWebExchange.from(request);

    AtomicReference<ServerWebExchange> captured = new AtomicReference<>();
    GatewayFilterChain chain = exchangeToFilter -> {
        captured.set(exchangeToFilter);
        return Mono.empty();
    };

    StepVerifier.create(correlationIdFilter.filter(exchange, chain))
        .verifyComplete();

    ServerWebExchange mutatedExchange = captured.get();
    assertThat(mutatedExchange).isNotNull();
    assertThat(mutatedExchange.getRequest().getHeaders().getFirst(CorrelationIdFilter.CORRELATION_ID_HEADER))
        .isEqualTo(existingCorrelationId);
    assertThat(mutatedExchange.getResponse().getHeaders().getFirst(CorrelationIdFilter.CORRELATION_ID_HEADER))
        .isEqualTo(existingCorrelationId);
    }
}
