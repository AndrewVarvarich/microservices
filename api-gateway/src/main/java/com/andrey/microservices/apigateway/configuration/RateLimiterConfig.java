package com.andrey.microservices.apigateway.configuration;

import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import org.springframework.cloud.gateway.filter.ratelimit.RedisRateLimiter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@Configuration
public class RateLimiterConfig {

    @Bean
    public KeyResolver ipKeyResolver() {
        return new KeyResolver() {
            @Override
            public Mono<String> resolve(ServerWebExchange exchange) {

                String forwardedFor = exchange.getRequest()
                        .getHeaders()
                        .getFirst("X-Forwarded-For");

                if (forwardedFor != null && !forwardedFor.isBlank()) {
                    String[] clientIp = forwardedFor.split(",");
                    return Mono.just(clientIp[0].trim());
                } else {
                    String clientIp = exchange.getRequest()
                            .getRemoteAddress()
                            .getAddress()
                            .getHostAddress();

                    return Mono.just(clientIp);
                }
            }
        };
    }

    @Bean
    @Primary
    public RedisRateLimiter productRateLimiter() {
        return new RedisRateLimiter(5, 5);
    }

    @Bean
    public RedisRateLimiter authRateLimiter() {
        return new RedisRateLimiter(2, 2);
    }
}

