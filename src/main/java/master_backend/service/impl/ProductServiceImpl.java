package master_backend.service.impl;

import lombok.RequiredArgsConstructor;
import master_backend.dto.record.PageResponse;
import master_backend.dto.record.ProductRequest;
import master_backend.dto.record.ProductResponse;
import master_backend.entity.Product;
import master_backend.exception.AppException;
import master_backend.exception.ErrorCode;
import master_backend.mapper.ProductMapper;
import master_backend.repository.ProductRepository;
import master_backend.repository.specification.ProductSpecification;
import master_backend.service.ProductService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    // Danh sách các trường hợp lệ được phép sort (Tránh client gửi bậy bạ lên)
    private static final Set<String> ALLOWED_SORT_FIELDS = Set.of("id", "name", "price", "category");

    @Override
    public PageResponse<ProductResponse> getAllProducts(String keyword, String name, String category, BigDecimal minPrice, BigDecimal maxPrice, int page, int size, String sortBy, String sortDir) {
        // 1. Chuẩn hóa tham số page (Client gửi lên page = 1 nhưng JPA hiểu là 0) và giới hạn size là 100
        int pageNumber = Math.max(page - 1, 0);
        int pageSize = Math.min(Math.max(size, 10), 100);

        // 2. Kiểm tra cột sort phải hợp lệ (nếu sai thì mặc định sort theo id)
        String validaSortField = ALLOWED_SORT_FIELDS.contains(sortBy) ? sortBy : "id";
        Sort sort = sortDir.equalsIgnoreCase("desc") ? Sort.by(validaSortField).descending() : Sort.by(validaSortField).ascending();

        Pageable pageable = PageRequest.of(pageNumber, pageSize, sort);


        // 3. Tạo điều kiện lọc tự độc và truy vấn database.
        Specification<Product> spec = ProductSpecification.filterProducts(keyword, name, category, minPrice, maxPrice);
        Page<ProductResponse> products = productRepository.findAll(spec, pageable).map(productMapper::toResponse);

        // 4. bọc vào một pageresponse chuẩn.
        return PageResponse.from(products);
    }

    @Override
    public void deleteById(Long id) {
        productRepository.deleteById(id);
    }

    @Override
    public ProductResponse createProduct(ProductRequest productRequest) {
        Product product = productRepository.save(productMapper.toEntity(productRequest));
        return productMapper.toResponse(product);
    }

    @Override
    public ProductResponse updateProduct(Long id, ProductRequest productRequest) {
        Product product = productRepository.findById(id).orElseThrow(() -> new AppException(ErrorCode.PRODUCT_NOT_FOUND));
        productMapper.updateProductFromRequest(productRequest, product);
        productRepository.save(product);
        return productMapper.toResponse(product);
    }
}
