package com.sivalabs.orderservice.jobs;

import com.sivalabs.orderservice.domain.OrderEventService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@Slf4j
class OrderEventsPublishingJob {

	private final OrderEventService orderEventService;

	OrderEventsPublishingJob(OrderEventService orderEventService) {
		this.orderEventService = orderEventService;
	}

	@Scheduled(cron = "${orders.publish-order-events-job-cron}")
	public void publishOrderEvents() {
		// LockAssert.assertLocked();
		// log.info("Publishing Order Events at {}", Instant.now());
		orderEventService.publishOrderEvents();
	}

}
