package com.sivalabs.orderservice.web.controllers;

import com.sivalabs.orderservice.domain.OrderNotFoundException;
import com.sivalabs.orderservice.domain.OrderService;
import com.sivalabs.orderservice.domain.SecurityService;
import com.sivalabs.orderservice.domain.models.CreateOrderRequest;
import com.sivalabs.orderservice.domain.models.CreateOrderResponse;
import com.sivalabs.orderservice.domain.models.OrderDTO;
import com.sivalabs.orderservice.domain.models.OrderSummary;
import jakarta.validation.Valid;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
@Slf4j
class OrderController {

	private final OrderService orderService;
	private final SecurityService securityService;

	OrderController(OrderService orderService, SecurityService securityService) {
		this.orderService = orderService;
		this.securityService = securityService;
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	CreateOrderResponse createOrder(@Valid @RequestBody CreateOrderRequest request) {
		String userName = securityService.getLoginUserName();
		log.info("Creating order for user: {}", userName);
		return orderService.createOrder(userName, request);
	}

	@GetMapping
	List<OrderSummary> getOrders() {
		String userName = securityService.getLoginUserName();
		log.info("Fetching orders for user: {}", userName);
		return orderService.findOrders(userName);
	}

	@GetMapping(value = "/{orderNumber}")
	OrderDTO getOrder(@PathVariable(value = "orderNumber") String orderNumber) {
		log.info("Fetching order by id: {}", orderNumber);
		String userName = securityService.getLoginUserName();
		return orderService
				.findUserOrder(userName, orderNumber)
				.orElseThrow(() -> new OrderNotFoundException(orderNumber));
	}

}
