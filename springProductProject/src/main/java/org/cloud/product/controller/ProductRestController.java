package org.cloud.product.controller;

import java.util.List;

import org.cloud.product.dto.ProductDto;
import org.cloud.product.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class ProductRestController {

	private final ProductService productService;
	
	@GetMapping("/product")
	public ResponseEntity<List<ProductDto>> getProductList() throws Exception {
		List<ProductDto> list = productService.productList();
		return ResponseEntity.ok(list);
	}
	
	@PostMapping("/product")
	public ResponseEntity<String> insertProduct(@RequestBody ProductDto product) throws Exception {
		productService.insertProduct(product);
		return ResponseEntity.status(HttpStatus.CREATED).body("Product Insert successfully");
	}
	
	@GetMapping("/product/{num}")
	public ResponseEntity<ProductDto> getProductDetail(@PathVariable("num") int num) throws Exception {
		ProductDto product = productService.productDetail(num);
		if (product == null) {
			return ResponseEntity.notFound().build();
		}
		
		return ResponseEntity.ok(product);
	}
	
	@PutMapping("/product/{num}")
	public ResponseEntity<String> updateProduct(@PathVariable("num") int num, @RequestBody ProductDto product) throws Exception {
		product.setNum(num);
		productService.updateProduct(product);
		return ResponseEntity.ok("Product updated successfully");
	}
	
	@DeleteMapping("/product/{num}")
	public ResponseEntity<String> deleteProduct(@PathVariable("num") int num) throws Exception {
		productService.deleteProduct(num);
		return ResponseEntity.ok("Product deleted successfully");
	}
}




