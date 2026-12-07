package com.sivalabs.orderservice.clients.catalog;

import com.sivalabs.orderservice.ApplicationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;

@Configuration
class CatalogServiceClientConfig {

	@Bean
	RestClient catalogServiceRestClient(ApplicationProperties properties) {
		// spotless:off
		return RestClient.builder()
				.baseUrl(properties.catalogServiceUrl())
				.build();
		// spotless:on
	}

}
