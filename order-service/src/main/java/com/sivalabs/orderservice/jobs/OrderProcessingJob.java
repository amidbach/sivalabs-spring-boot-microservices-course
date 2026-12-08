package com.sivalabs.orderservice.jobs;

import com.sivalabs.orderservice.domain.OrderService;
import java.time.Instant;
import lombok.extern.slf4j.Slf4j;
import net.javacrumbs.shedlock.core.LockAssert;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@Slf4j
class OrderProcessingJob {

	private final OrderService orderService;

	OrderProcessingJob(OrderService orderService) {
		this.orderService = orderService;
	}

	@Scheduled(cron = "${orders.new-orders-job-cron}")
	@SchedulerLock(name = "processNewOrders")
	public void processNewOrders() {
		LockAssert.assertLocked();
		log.info("Processing new orders at {}", Instant.now());
		orderService.processNewOrders();
	}

}
