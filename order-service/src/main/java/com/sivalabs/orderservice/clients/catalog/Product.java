package com.sivalabs.orderservice.clients.catalog;

import java.math.BigDecimal;

// spotless:off
public record Product(
		String code,
		String name,
		String description,
		String imageUrl,
		BigDecimal price) {}
// spotless:on
