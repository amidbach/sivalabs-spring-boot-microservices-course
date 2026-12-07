package com.sivalabs.orderservice.clients.catalog;

import com.sivalabs.orderservice.ApplicationProperties;
import java.time.Duration;
import org.springframework.boot.http.client.ClientHttpRequestFactoryBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.web.client.RestClient;

@Configuration
class CatalogServiceClientConfig {

	@Bean
	RestClient catalogServiceRestClient(ApplicationProperties properties) {
		// spotless:off
		ClientHttpRequestFactory requestFactory = ClientHttpRequestFactoryBuilder.simple()
				.withCustomizer(customizer -> {
					customizer.setConnectTimeout(Duration.ofSeconds(5));
					customizer.setReadTimeout(Duration.ofSeconds(5));
				})
				.build();
/*
		HttpClientSettings settings = HttpClientSettings.defaults()
				.withConnectTimeout(Duration.ofSeconds(5))
				.withReadTimeout(Duration.ofSeconds(5));

		// Auto-detects classpath client (HttpComponents, Jetty, Reactor, JDK, or Simple)
		ClientHttpRequestFactory requestFactory = ClientHttpRequestFactoryBuilder.detect()
				.build(settings);
*/
		return RestClient.builder()
				.baseUrl(properties.catalogServiceUrl())
				.requestFactory(requestFactory)
				.build();
		// spotless:on
	}

}
