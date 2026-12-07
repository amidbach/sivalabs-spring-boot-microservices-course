package com.sivalabs.orderservice.domain;

import com.sivalabs.orderservice.domain.models.CreateOrderRequest;
import com.sivalabs.orderservice.domain.models.CreateOrderResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
@Slf4j
public class OrderService {

	private final OrderRepository orderRepository;
	private final OrderValidator orderValidator;

	OrderService(OrderRepository orderRepository, OrderValidator orderValidator) {
		this.orderRepository = orderRepository;
		this.orderValidator = orderValidator;
	}

	public CreateOrderResponse createOrder(String userName, CreateOrderRequest request) {
		orderValidator.validate(request);
		OrderEntity newOrder = OrderMapper.convertToEntity(request);
		newOrder.setUserName(userName);
		OrderEntity savedOrder = this.orderRepository.save(newOrder);
		log.info("Created Order with orderNumber={}", savedOrder.getOrderNumber());
		return new CreateOrderResponse(savedOrder.getOrderNumber());
	}

}
