package com.sivalabs.notificationservice.events;

import com.sivalabs.notificationservice.domain.NotificationService;
import com.sivalabs.notificationservice.domain.models.OrderCancelledEvent;
import com.sivalabs.notificationservice.domain.models.OrderCreatedEvent;
import com.sivalabs.notificationservice.domain.models.OrderDeliveredEvent;
import com.sivalabs.notificationservice.domain.models.OrderErrorEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

@Component
@Slf4j
class OrderEventHandler {

	private final NotificationService notificationService;

	OrderEventHandler(NotificationService notificationService) {
		this.notificationService = notificationService;
	}

	@RabbitListener(queues = "${notifications.new-orders-queue}")
	void handleOrderCreatedEvent(OrderCreatedEvent event) {
		log.info("Received a OrderCreatedEvent with orderNumber: {}: ", event.orderNumber());
		notificationService.sendOrderCreatedNotification(event);
	}

	@RabbitListener(queues = "${notifications.delivered-orders-queue}")
	void handleOrderDeliveredEvent(OrderDeliveredEvent event) {
		log.info("Received a OrderDeliveredEvent with orderNumber: {}: ", event.orderNumber());
		notificationService.sendOrderDeliveredNotification(event);
	}

	@RabbitListener(queues = "${notifications.cancelled-orders-queue}")
	void handleOrderCancelledEvent(OrderCancelledEvent event) {
		log.info("Received a OrderCancelledEvent with orderNumber: {}: ", event.orderNumber());
		notificationService.sendOrderCancelledNotification(event);
	}

	@RabbitListener(queues = "${notifications.error-orders-queue}")
	void handleOrderErrorEvent(OrderErrorEvent event) {
		log.info("Received a OrderErrorEvent with orderNumber: {}: ", event.orderNumber());
		notificationService.sendOrderErrorEventNotification(event);
	}

}
