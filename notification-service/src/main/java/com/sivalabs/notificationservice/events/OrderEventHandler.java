package com.sivalabs.notificationservice.events;

import com.sivalabs.notificationservice.domain.NotificationService;
import com.sivalabs.notificationservice.domain.OrderEventEntity;
import com.sivalabs.notificationservice.domain.OrderEventRepository;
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
	private final OrderEventRepository orderEventRepository;

	OrderEventHandler(NotificationService notificationService, OrderEventRepository orderEventRepository) {
		this.notificationService = notificationService;
		this.orderEventRepository = orderEventRepository;
	}

	@RabbitListener(queues = "${notifications.new-orders-queue}")
	void handleOrderCreatedEvent(OrderCreatedEvent event) {
		if (orderEventRepository.existsByEventId(event.eventId())) {
			log.warn("Received duplicate OrderCreatedEvent with eventId: {}", event.eventId());
			return;
		}
		log.info("Received a OrderCreatedEvent with orderNumber: {}: ", event.orderNumber());
		notificationService.sendOrderCreatedNotification(event);
		saveNotifiedEvent(event.eventId());
	}

	@RabbitListener(queues = "${notifications.delivered-orders-queue}")
	void handleOrderDeliveredEvent(OrderDeliveredEvent event) {
		if (orderEventRepository.existsByEventId(event.eventId())) {
			log.warn("Received duplicate OrderDeliveredEvent with eventId: {}", event.eventId());
			return;
		}
		log.info("Received a OrderDeliveredEvent with orderNumber: {}: ", event.orderNumber());
		notificationService.sendOrderDeliveredNotification(event);
		saveNotifiedEvent(event.eventId());
	}

	@RabbitListener(queues = "${notifications.cancelled-orders-queue}")
	void handleOrderCancelledEvent(OrderCancelledEvent event) {
		if (orderEventRepository.existsByEventId(event.eventId())) {
			log.warn("Received duplicate OrderCancelledEvent with eventId: {}", event.eventId());
			return;
		}
		log.info("Received a OrderCancelledEvent with orderNumber: {}: ", event.orderNumber());
		notificationService.sendOrderCancelledNotification(event);
		saveNotifiedEvent(event.eventId());
	}

	@RabbitListener(queues = "${notifications.error-orders-queue}")
	void handleOrderErrorEvent(OrderErrorEvent event) {
		if (orderEventRepository.existsByEventId(event.eventId())) {
			log.warn("Received duplicate OrderErrorEvent with eventId: {}", event.eventId());
			return;
		}
		log.info("Received a OrderErrorEvent with orderNumber: {}: ", event.orderNumber());
		notificationService.sendOrderErrorEventNotification(event);
		saveNotifiedEvent(event.eventId());
	}

	private void saveNotifiedEvent(String eventId) {
		OrderEventEntity orderEvent = new OrderEventEntity(eventId);
		orderEventRepository.save(orderEvent);
	}

}
