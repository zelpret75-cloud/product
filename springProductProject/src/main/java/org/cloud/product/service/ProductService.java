package org.cloud.product.service;

import java.util.List;

import org.cloud.product.dto.ProductDto;

public interface ProductService {

	List<ProductDto> productList() throws Exception;
	void insertProduct(ProductDto product) throws Exception;
	ProductDto productDetail(int num) throws Exception;
	void updateProduct(ProductDto product) throws Exception;
	void deleteProduct(int num) throws Exception;
}
