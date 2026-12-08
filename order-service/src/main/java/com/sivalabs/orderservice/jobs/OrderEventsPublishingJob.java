package com.sivalabs.orderservice.jobs;

import com.sivalabs.orderservice.domain.OrderEventService;
import java.time.Instant;
import lombok.extern.slf4j.Slf4j;
import net.javacrumbs.shedlock.core.LockAssert;
import net.javacrumbs.shedlock.spring.annotation.SchedulerLock;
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
	@SchedulerLock(name = "publishOrderEvents")
	public void publishOrderEvents() {
		LockAssert.assertLocked();
		log.info("Publishing Order Events at {}", Instant.now());
		orderEventService.publishOrderEvents();
	}

}
