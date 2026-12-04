package master_backend.repository.specification;

import jakarta.persistence.criteria.Predicate;
import master_backend.entity.Product;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.StringUtils;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

public class ProductSpecification {

    public static Specification<Product> filterProducts(String keyword, String name, String category, BigDecimal minPrice, BigDecimal maxPrice) {
        return ((root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            // 1. tìm kiếm chung với từ khóa keyword.
            if(StringUtils.hasText(keyword)) {
                String pattern = "%" + keyword.trim().toLowerCase() + "%";
                Predicate byFullName = cb.like(cb.lower(root.get("name")), pattern);
                Predicate byCategory = cb.like(cb.lower(root.get("category")), pattern);
                predicates.add(cb.or(byFullName, byCategory));
            }


            // 2. Lọc theo name chính xác hoặc gần đúng
            if(StringUtils.hasText(name)) {
                predicates.add(cb.like(cb.lower(root.get("name")), "%" + name.trim().toLowerCase() + "%"));
            }

            // 3. Lọc theo category chính xác hoặc gần đúng
            if(StringUtils.hasText(category)) {
                predicates.add(cb.like(cb.lower(root.get("category")), "%" + category.trim().toLowerCase() + "%"));
            }

            // 4. Lọc điều kiện theo giá nằm trong 1 khoản
            if(minPrice != null && maxPrice != null) {
                predicates.add(cb.between(root.get("price"), minPrice, maxPrice));
            } else if(minPrice != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.get("price"), minPrice));
            } else if(maxPrice != null) {
                predicates.add(cb.lessThanOrEqualTo(root.get("price"), maxPrice));
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        });
    }
}
