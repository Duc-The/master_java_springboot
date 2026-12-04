package master_backend.controller;

import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import master_backend.common.ApiResponse;
import master_backend.dto.record.PageResponse;
import master_backend.dto.record.ProductRequest;
import master_backend.dto.record.ProductResponse;
import master_backend.service.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;


@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
public class ProductController {
    private final ProductService productService;


    @GetMapping
    public ResponseEntity<ApiResponse<PageResponse<ProductResponse>>> searchProducts(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) BigDecimal minPrice,
            @RequestParam(required = false) BigDecimal maxPrice,
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "id") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir,
            HttpServletRequest request
    ) {
        PageResponse<ProductResponse> result = productService.getAllProducts(keyword, name, category, minPrice, maxPrice, page, size, sortBy, sortDir);
        return ResponseEntity.ok(
                ApiResponse.success(
                        HttpStatus.OK,
                        "Lấy danh sách sản phẩm thành công",
                        request.getRequestURI(),
                        result
                )
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ProductResponse>> createProducts(@RequestBody ProductRequest request, HttpServletRequest httpServletRequest) {
        return ResponseEntity.ok(
                ApiResponse.success(
                        HttpStatus.CREATED,
                        "Thêm sản phẩm thành công",
                        httpServletRequest.getRequestURI(),
                        productService.createProduct(request)
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<String>> deleteProduct(@PathVariable("id") Long id, HttpServletRequest httpServletRequest) {
        productService.deleteById(id);
        return ResponseEntity.ok(
                ApiResponse.success(
                        HttpStatus.NO_CONTENT,
                        "Xóa sản phẩm thành công",
                        httpServletRequest.getRequestURI()
                )
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ProductResponse>> updateProduct(@PathVariable("id") Long id, @RequestBody ProductRequest productRequest, HttpServletRequest httpServletRequest) {
        ProductResponse productResponse = productService.updateProduct(id, productRequest);
        return ResponseEntity.ok(
                ApiResponse.success(
                        HttpStatus.OK,
                        "Cập nhật sản phẩm thành công",
                        httpServletRequest.getRequestURI(),
                        productResponse
                )
        );
    }


}
