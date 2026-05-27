package com.example.demo.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

	@Mock
	private ProductRepository productRepository;

	@InjectMocks
	private ProductService productService;

	@Test
	void getByIdReturnsProduct() {
		Product product = new Product();
		product.setId(1L);
		product.setName("Laptop");
		product.setPrice(1200.00);
		product.setCategory("Electronics");

		when(productRepository.findById(1L)).thenReturn(Optional.of(product));

		Product result = productService.getById(1L);

		assertEquals("Laptop", result.getName());
	}
}
