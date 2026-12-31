package org.cloud.product.mapper;

import java.util.List;

import org.apache.ibatis.annotations.Mapper;
import org.cloud.product.dto.ProductDto;

@Mapper
public interface ProductMapper {

	List<ProductDto> productList() throws Exception;
	void insertProduct(ProductDto product) throws Exception;
	ProductDto productDetail(int num) throws Exception;
	void updateProduct(ProductDto product) throws Exception;
	void deleteProduct(int num) throws Exception;
}
