package com.sivalabs.orderservice.domain;

import com.sivalabs.orderservice.ApplicationProperties;
import com.sivalabs.orderservice.domain.models.OrderCreatedEvent;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;

@Component
class OrderEventPublisher {
	private final RabbitTemplate rabbitTemplate;
	private final ApplicationProperties properties;

	OrderEventPublisher(RabbitTemplate rabbitTemplate, ApplicationProperties properties) {
		this.rabbitTemplate = rabbitTemplate;
		this.properties = properties;
	}

	public void publish(OrderCreatedEvent event) {
		this.send(properties.newOrdersQueue(), event);
	}

	private void send(String routingKey, Object payload) {
		rabbitTemplate.convertAndSend(properties.orderEventsExchange(), routingKey, payload);
	}

}
