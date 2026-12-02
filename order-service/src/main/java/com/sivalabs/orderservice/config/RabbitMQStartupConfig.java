package com.sivalabs.orderservice.config;

import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;

// @Configuration
public class RabbitMQStartupConfig {

	@Bean
	public ApplicationRunner runner(ConnectionFactory connectionFactory) {
		return args -> connectionFactory.createConnection().close();
	}

}
