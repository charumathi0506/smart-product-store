
package com.smartstore.api_gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.cloud.gateway.filter.ratelimit.RedisRateLimiter;
import org.springframework.cloud.gateway.filter.ratelimit.KeyResolver;
import reactor.core.publisher.Mono;

import org.springframework.cloud.gateway.route.RouteLocator;
import org.springframework.cloud.gateway.route.builder.RouteLocatorBuilder;

@Configuration
public class GatewayConfig {
	@Bean
	public RedisRateLimiter redisRateLimiter() {
	    return new RedisRateLimiter(5, 10);
	}
	
	@Bean
	public KeyResolver userKeyResolver() {
	    return exchange -> Mono.just(
	        exchange.getRequest()
	                .getRemoteAddress()
	                .getAddress()
	                .getHostAddress()
	    );
	}

    @Bean
    public RouteLocator customRouteLocator(
            RouteLocatorBuilder builder) {

        return builder.routes()


        		.route("product-service", route -> route
        				.path("/products/**")
        				.filters(filters -> filters
        						.requestRateLimiter(config -> config
        								.setRateLimiter(redisRateLimiter())
        								.setKeyResolver(userKeyResolver()))
        						.circuitBreaker(config -> config
        								.setName("productService")
        								.setFallbackUri("forward:/fallback/products")))
        				.uri("lb://PRODUCT-SERVICE"))


        		.route("inventory-service", route -> route
        			    .path("/inventory/**")
        			    .filters(filters -> filters.requestRateLimiter(config -> config
        			        .setRateLimiter(redisRateLimiter())
        			        .setKeyResolver(userKeyResolver())))
        			    .uri("lb://INVENTORY-SERVICE"))	 

                .build();
    }
}
