package master_backend.dto.record;

import org.springframework.data.domain.Page;

import java.util.List;

public record PageResponse<T>(
        int page, // tính từ 1 cho FE dễ hiểu
        int size, // số phần tử trên 1 trang.
        long totalElements, // tổng số phần tử bản ghi tìm thấy
        int totalPage, // tổng số trang,
        boolean first, // có phải trang đầu tiên không,
        boolean last, // có phải trang cuối cùng không,
        List<T> content // danh sách dữ liệu thực tế
) {

    public static <T> PageResponse<T> from(Page<T> pageData) {
        return new PageResponse<>(
                pageData.getNumber() + 1,
                pageData.getSize(),
                pageData.getTotalElements(),
                pageData.getTotalPages(),
                pageData.isFirst(),
                pageData.isLast(),
                pageData.getContent()
        );
    }

}
