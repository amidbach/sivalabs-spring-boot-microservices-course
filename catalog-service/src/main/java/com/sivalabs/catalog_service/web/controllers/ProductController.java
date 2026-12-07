package com.sivalabs.catalog_service.web.controllers;

import com.sivalabs.catalog_service.domain.PagedResult;
import com.sivalabs.catalog_service.domain.Product;
import com.sivalabs.catalog_service.domain.ProductNotFoundException;
import com.sivalabs.catalog_service.domain.ProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
class ProductController {
	private static final Logger log = LoggerFactory.getLogger(ProductController.class);
	private final ProductService productService;

	ProductController(ProductService productService) {
		this.productService = productService;
	}

	@GetMapping
	PagedResult<Product> getProducts(@RequestParam(name = "page", defaultValue = "1") int pageNo) {
		log.info("Fetching products for page: {}", pageNo);
		return productService.getProducts(pageNo);
	}

	@GetMapping("/{code}")
	ResponseEntity<Product> getProductByCode(@PathVariable String code) {
		log.info("Fetching product for code: {}", code);
		sleep();
		return productService
				.getProductByCode(code)
				.map(ResponseEntity::ok)
				.orElseThrow(() -> ProductNotFoundException.forCode(code));
	}

	void sleep() {
		try {
			Thread.sleep(6000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}

}
