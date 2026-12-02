package com.sivalabs.orderservice.config;

import org.springframework.amqp.rabbit.connection.ConnectionFactory;
import org.springframework.boot.ApplicationRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class RabbitMQStartupConfig {

	@Bean
	public ApplicationRunner runner(ConnectionFactory connectionFactory) {
		return args -> connectionFactory.createConnection().close();
	}

}
