package com.sivalabs.notificationservice.events;

import com.sivalabs.notificationservice.domain.models.OrderCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class OrderEventHandler {

	@RabbitListener(queues = "${notifications.new-orders-queue}")
	void handleOrderCreatedEvent(OrderCreatedEvent event) {
		log.info("Order Created Event: {}", event);
	}

}
