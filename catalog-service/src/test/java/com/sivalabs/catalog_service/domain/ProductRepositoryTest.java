package com.sivalabs.catalog_service.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.List;
import lombok.AccessLevel;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

@DataJpaTest(properties = {
		"spring.test.database.replace=none",
		"spring.datasource.url=jdbc:tc:postgresql:18-alpine:///db",
})
// @Import(TestcontainersConfiguration.class)
@Sql("/test-data.sql")
@Slf4j( // spotless:off
		access = AccessLevel.PROTECTED,     // <-- The generated 'log' field is protected, allowing subclasses to use it directly
		topic = "[catalog-service]"         // <-- By default, the logger name (or topic) is the fully qualified name of the class
)                                           //     Why use a custom topic? ==> Log Aggregation, Filtering, etc.     // spotless:on
class ProductRepositoryTest {

	@Autowired
	private ProductRepository productRepository;

	// You don't need to test the methods provided by Spring Data JPA.
	// This test is to demonstrate how to write tests for the repository layer.
	@Test
	void shouldGetAllProducts() {
		List<ProductEntity> products = productRepository.findAll();
		int expectedProducts = 13;
		int productsFound = products.size();
		log.debug(
				"Next Error Assertion --> Expected {} 'Product' entities: {} {} were found.",
				expectedProducts,
				(expectedProducts != productsFound ? "BUT" : "AND"),
				productsFound);
		assertThat(products).hasSize(expectedProducts);
	}

	@Test
	void shouldGetProductByCode() {
		ProductEntity product = productRepository.findByCode("P100").orElseThrow();
		assertThat(product.getCode()).isEqualTo("P100");
		assertThat(product.getName()).isEqualTo("The Hunger Games");
		assertThat(product.getDescription()).isEqualTo("Winning will make you famous. Losing means certain death...");
		assertThat(product.getPrice()).isEqualTo(new BigDecimal("34.0"));
	}

	@Test
	void shouldReturnEmptyWhenProductCodeNotExists() {
		assertThat(productRepository.findByCode("invalid_product_code")).isEmpty();
	}

}
