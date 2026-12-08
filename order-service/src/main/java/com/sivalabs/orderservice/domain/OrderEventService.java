package com.sivalabs.orderservice.domain;

import com.sivalabs.orderservice.domain.models.*;
import java.util.List;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import tools.jackson.databind.json.JsonMapper;

@Service
@Transactional
@Slf4j
public class OrderEventService {

	private final OrderEventRepository orderEventRepository;
	private final OrderEventPublisher orderEventPublisher;
	private final JsonMapper jsonMapper;

	OrderEventService(
			OrderEventRepository orderEventRepository, OrderEventPublisher orderEventPublisher, JsonMapper jsonMapper) {
		this.orderEventRepository = orderEventRepository;
		this.orderEventPublisher = orderEventPublisher;
		this.jsonMapper = jsonMapper;
	}

	void save(OrderCreatedEvent event) {
		OrderEventEntity orderEvent = new OrderEventEntity();
		orderEvent.setEventId(event.eventId());
		orderEvent.setEventType(OrderEventType.ORDER_CREATED);
		orderEvent.setOrderNumber(event.orderNumber());
		orderEvent.setCreatedAt(event.createdAt());
		orderEvent.setPayload(toJsonPayload(event));

		this.orderEventRepository.save(orderEvent);
	}

	void save(OrderDeliveredEvent event) {
		OrderEventEntity orderEvent = new OrderEventEntity();
		orderEvent.setEventId(event.eventId());
		orderEvent.setEventType(OrderEventType.ORDER_DELIVERED);
		orderEvent.setOrderNumber(event.orderNumber());
		orderEvent.setCreatedAt(event.createdAt());
		orderEvent.setPayload(toJsonPayload(event));
		this.orderEventRepository.save(orderEvent);
	}

	void save(OrderCancelledEvent event) {
		OrderEventEntity orderEvent = new OrderEventEntity();
		orderEvent.setEventId(event.eventId());
		orderEvent.setEventType(OrderEventType.ORDER_CANCELLED);
		orderEvent.setOrderNumber(event.orderNumber());
		orderEvent.setCreatedAt(event.createdAt());
		orderEvent.setPayload(toJsonPayload(event));
		this.orderEventRepository.save(orderEvent);
	}

	void save(OrderErrorEvent event) {
		OrderEventEntity orderEvent = new OrderEventEntity();
		orderEvent.setEventId(event.eventId());
		orderEvent.setEventType(OrderEventType.ORDER_PROCESSING_FAILED);
		orderEvent.setOrderNumber(event.orderNumber());
		orderEvent.setCreatedAt(event.createdAt());
		orderEvent.setPayload(toJsonPayload(event));
		this.orderEventRepository.save(orderEvent);
	}

	public void publishOrderEvents() {
		Sort sort = Sort.by("createdAt").ascending();
		List<OrderEventEntity> events = orderEventRepository.findAll(sort); // TODO (bachir): Consider pagination...
		log.info("Found {} Order Events to be published", events.size());
		for (OrderEventEntity event : events) {
			this.publishEvent(event);
			orderEventRepository.delete(event);
		}
	}

	private void publishEvent(OrderEventEntity event) {
		OrderEventType eventType = event.getEventType();
		switch (eventType) {
			case ORDER_CREATED :
				OrderCreatedEvent orderCreatedEvent = fromJsonPayload(event.getPayload(), OrderCreatedEvent.class);
				orderEventPublisher.publish(orderCreatedEvent);
				break;
			case ORDER_DELIVERED :
				OrderDeliveredEvent orderDeliveredEvent = fromJsonPayload(event.getPayload(),
						OrderDeliveredEvent.class);
				orderEventPublisher.publish(orderDeliveredEvent);
				break;
			case ORDER_CANCELLED :
				OrderCancelledEvent orderCancelledEvent = fromJsonPayload(event.getPayload(),
						OrderCancelledEvent.class);
				orderEventPublisher.publish(orderCancelledEvent);
				break;
			case ORDER_PROCESSING_FAILED :
				OrderErrorEvent orderErrorEvent = fromJsonPayload(event.getPayload(), OrderErrorEvent.class);
				orderEventPublisher.publish(orderErrorEvent);
				break;
			default :
				log.warn("Unsupported OrderEventType: {}", eventType);
		}
	}

	private String toJsonPayload(Object object) {
		return jsonMapper.writeValueAsString(object);
	}

	private <T> T fromJsonPayload(String json, Class<T> type) {
		return jsonMapper.readValue(json, type);
	}

}
