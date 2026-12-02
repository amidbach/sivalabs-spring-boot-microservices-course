package com.sivalabs.orderservice.web.controllers;

import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Service
@Slf4j
class RabbitMQListener {

	@RabbitListener(queues = "${orders.new-orders-queue}")
	public void handleNewOrder(MyPayload payload) {
		log.debug("New Order: " + payload.content());
	}

	@RabbitListener(queues = "${orders.delivered-orders-queue}")
	public void handleDeliveredOrder(MyPayload payload) {
		log.debug("New Delivered: " + payload.content());
	}

}
