package com.sivalabs.orderservice;

import org.springframework.boot.test.context.TestConfiguration;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.context.annotation.Bean;
import org.springframework.test.context.DynamicPropertyRegistrar;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.containers.RabbitMQContainer;
import org.testcontainers.utility.DockerImageName;

@TestConfiguration(proxyBeanMethods = false)
public class ContainersConfig {

	@Bean
	@ServiceConnection
	PostgreSQLContainer<?> postgresContainer() {
		return new PostgreSQLContainer<>(DockerImageName.parse("postgres:18-alpine"));
	}

	// spotless:off
	@Bean
	RabbitMQContainer rabbitContainer() {
		return new RabbitMQContainer(DockerImageName.parse("rabbitmq:4.0.4-alpine"));
	}

	@Bean
	DynamicPropertyRegistrar rabbitPropertiesRegistrar(RabbitMQContainer rabbitContainer) {
		return registry -> {
			registry.add("spring.rabbitmq.host", rabbitContainer::getHost);
			registry.add("spring.rabbitmq.port", rabbitContainer::getAmqpPort);
			registry.add("spring.rabbitmq.username", rabbitContainer::getAdminUsername);
			registry.add("spring.rabbitmq.password", rabbitContainer::getAdminPassword);
		};
	}
/*
	@DynamicPropertySource
	static void registerRabbitProperties(DynamicPropertyRegistry registry, RabbitMQContainer rabbitContainer) {
		registry.add("spring.rabbitmq.host", rabbitContainer::getHost);
		registry.add("spring.rabbitmq.port", rabbitContainer::getAmqpPort);
	}
*/
	// spotless:on

}
