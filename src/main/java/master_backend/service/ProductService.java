package master_backend.service;

import master_backend.dto.record.PageResponse;
import master_backend.dto.record.ProductRequest;
import master_backend.dto.record.ProductResponse;

import java.math.BigDecimal;


public interface ProductService {
    PageResponse<ProductResponse> getAllProducts(String keyword, String name, String category, BigDecimal minPrice, BigDecimal maxPrice, int page, int size, String sortBy, String sortDir);

    void deleteById(Long id);

    ProductResponse createProduct(ProductRequest productRequest);

    ProductResponse updateProduct(Long id, ProductRequest productRequest);
}
