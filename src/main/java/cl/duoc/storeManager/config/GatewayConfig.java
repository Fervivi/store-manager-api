/*
 * Copyright © 2026 DuocUC FullStack 1
 * Eduardo Bray
 * Rodrigo Callealta
 * Fernando Villalobos
 */
package cl.duoc.storeManager.config;

import static org.springframework.cloud.gateway.server.mvc.filter.BeforeFilterFunctions.rewritePath;
import static org.springframework.cloud.gateway.server.mvc.filter.FilterFunctions.uri;
import static org.springframework.cloud.gateway.server.mvc.filter.LoadBalancerFilterFunctions.lb;
import static org.springframework.cloud.gateway.server.mvc.handler.GatewayRouterFunctions.route;
import static org.springframework.cloud.gateway.server.mvc.handler.HandlerFunctions.http;
import static org.springframework.cloud.gateway.server.mvc.predicate.GatewayRequestPredicates.path;

import java.net.URI;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;
import org.springframework.web.servlet.function.HandlerFilterFunction;
import org.springframework.web.servlet.function.RouterFunction;
import org.springframework.web.servlet.function.ServerResponse;

@Slf4j
@Configuration
public class GatewayConfig {

    @Value("${app.service.carts.base-url}")
    private String cartsBaseUrl;

    @Value("${app.service.products.base-url}")
    private String productsBaseUrl;

    @Value("${app.service.sales.base-url}")
    private String salesBaseUrl;

    @Bean
    public RouterFunction<ServerResponse> domainRoutes() {
        return route("products_passthrough")
                .route(path("/api/v1/store-manager/products/**"), http())
                .before(rewritePath("/api/v1/store-manager/(?<segment>.*)", "/api/v1/${segment}"))
                .filter(getRoutingFilter(productsBaseUrl))
                .build()
                .and(route("carts_passthrough")
                        .route(path("/api/v1/store-manager/carts/**"), http())
                        .before(rewritePath("/api/v1/store-manager/(?<segment>.*)", "/api/v1/${segment}"))
                        .filter(getRoutingFilter(cartsBaseUrl))
                        .build())
                .and(route("sales_passthrough")
                        .route(path("/api/v1/store-manager/sales/**"), http())
                        .before(rewritePath("/api/v1/store-manager/(?<segment>.*)", "/api/v1/${segment}"))
                        .filter(getRoutingFilter(salesBaseUrl))
                        .build());
    }

    @Bean
    @Profile("dev")
    public RouterFunction<ServerResponse> swaggerDevRoutes() {
        return route("swagger_products_passthrough")
                .route(path("/store-manager/api/v1/products/**"), http())
                .before(rewritePath("/store-manager/(?<segment>.*)", "/${segment}"))
                .filter(getRoutingFilter(productsBaseUrl))
                .build()
                .and(route("swagger_carts_passthrough")
                        .route(path("/store-manager/api/v1/carts/**"), http())
                        .before(rewritePath("/store-manager/(?<segment>.*)", "/${segment}"))
                        .filter(getRoutingFilter(cartsBaseUrl))
                        .build())
                .and(route("swagger_sales_passthrough")
                        .route(path("/store-manager/api/v1/sales/**"), http())
                        .before(rewritePath("/store-manager/(?<segment>.*)", "/${segment}"))
                        .filter(getRoutingFilter(salesBaseUrl))
                        .build())
                .and(route("carts_docs")
                        .route(path("/carts/v3/api-docs"), http())
                        .before(rewritePath("/carts/(?<segment>.*)", "/${segment}"))
                        .filter(getRoutingFilter(cartsBaseUrl))
                        .build())
                .and(route("products_docs")
                        .route(path("/products/v3/api-docs"), http())
                        .before(rewritePath("/products/(?<segment>.*)", "/${segment}"))
                        .filter(getRoutingFilter(productsBaseUrl))
                        .build())
                .and(route("sales_docs")
                        .route(path("/sales/v3/api-docs"), http())
                        .before(rewritePath("/sales/(?<segment>.*)", "/${segment}"))
                        .filter(getRoutingFilter(salesBaseUrl))
                        .build());
    }

    private HandlerFilterFunction<ServerResponse, ServerResponse> getRoutingFilter(String url) {
        log.info("Routing URL: '{}'", url);
        return isLocalURL(url) ? uri(url) : lb(URI.create(url).getHost());
    }

    private boolean isLocalURL(String url) {
        if (url == null || url.isBlank()) {
            throw new IllegalArgumentException("Missing domain service url");
        }
        try {
            String host = URI.create(url).getHost();
            return host != null
                    && (!url.startsWith("lb://"))
                    && (host.equalsIgnoreCase("localhost")
                            || host.equals("127.0.0.1")
                            || host.equals("[::1]")
                            || host.equals("0:0:0:0:0:0:0:1"));
        } catch (IllegalArgumentException err) {
            throw new IllegalArgumentException("Bad domain service url: " + url);
        }
    }
}
