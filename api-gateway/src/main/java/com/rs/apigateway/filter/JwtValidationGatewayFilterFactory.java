package com.rs.apigateway.filter;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.core.io.buffer.DataBuffer;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.server.reactive.ServerHttpRequest;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;


@Component
public class JwtValidationGatewayFilterFactory
        extends AbstractGatewayFilterFactory<Object> {

    private final WebClient webClient;
    @Value("${auth.service.url}")
    private String authServiceUrl;
    public JwtValidationGatewayFilterFactory() {
        super(Object.class);
        this.webClient = WebClient.builder()
                .build();
        System.out.println(" JWT Filter initialized with auth service URL: " + authServiceUrl);
    }

    @Override
    public GatewayFilter apply(Object config) {
        return (exchange, chain) -> {
            String authHeader = exchange.getRequest().getHeaders().getFirst("Authorization");

            if (authHeader == null || !authHeader.startsWith("Bearer ")) {
                System.err.println(" Missing or malformed Authorization header");
                exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                return exchange.getResponse().setComplete();
            }

            String token = authHeader.substring(7).trim();
            System.out.println("🔍 Extracted token: " + token);

            System.out.println("🔧 Calling auth-service at: " + authServiceUrl + "/token");

            return webClient.get()
                    .uri(authServiceUrl+"/token")
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + token)
                    .exchange()
                    .flatMap(response -> {
                        HttpStatusCode status = response.statusCode();
                        System.out.println(" Auth service responded with: " + status);

                        if (status.is2xxSuccessful()) {
                            System.out.println(" Token valid — proceeding to patient service");
                            return chain.filter(exchange);
                        } else {
                            System.err.println(" Auth service rejected token with status: " + status);
                            exchange.getResponse().setStatusCode(status);
                            // Optional: return JSON body
                            exchange.getResponse().getHeaders().add("Content-Type", "application/json");
                            String json = "{\"error\":\"UNAUTHORIZED\",\"message\":\"Invalid or expired JWT\"}";
                            DataBuffer buffer = exchange.getResponse().bufferFactory().wrap(json.getBytes());
                            return exchange.getResponse().writeWith(Mono.just(buffer));
                        }
                    })
                    .onErrorResume(throwable -> {
                        System.err.println(" Network error calling auth-service: " + throwable.getMessage());
                        exchange.getResponse().setStatusCode(HttpStatus.UNAUTHORIZED);
                        exchange.getResponse().getHeaders().add("Content-Type", "application/json");
                        String json = "{\"error\":\"UNAUTHORIZED\",\"message\":\"Authentication service unavailable\"}";
                        DataBuffer buffer = exchange.getResponse().bufferFactory().wrap(json.getBytes());
                        return exchange.getResponse().writeWith(Mono.just(buffer));
                    });
        };
    }

}