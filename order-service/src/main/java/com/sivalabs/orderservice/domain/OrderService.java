package com.sivalabs.orderservice.domain;

import com.sivalabs.orderservice.domain.models.CreateOrderRequest;
import com.sivalabs.orderservice.domain.models.CreateOrderResponse;
import com.sivalabs.orderservice.domain.models.OrderCreatedEvent;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@Slf4j
public class OrderService {

	private final OrderRepository orderRepository;
	private final OrderValidator orderValidator;
	private final OrderEventService orderEventService;

	OrderService(OrderRepository orderRepository, OrderValidator orderValidator, OrderEventService orderEventService) {
		this.orderRepository = orderRepository;
		this.orderValidator = orderValidator;
		this.orderEventService = orderEventService;
	}

	public CreateOrderResponse createOrder(String userName, CreateOrderRequest request) {
		orderValidator.validate(request);
		OrderEntity newOrder = OrderMapper.convertToEntity(request);
		newOrder.setUserName(userName);
		OrderEntity savedOrder = this.orderRepository.save(newOrder);
		log.info("Created Order with orderNumber={}", savedOrder.getOrderNumber());
		OrderCreatedEvent orderCreatedEvent = OrderEventMapper.buildOrderCreatedEvent(savedOrder);
		orderEventService.save(orderCreatedEvent);
		return new CreateOrderResponse(savedOrder.getOrderNumber());
	}

}
