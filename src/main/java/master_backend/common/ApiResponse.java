package master_backend.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.springframework.http.HttpStatus;

import java.time.LocalDateTime;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ApiResponse<T>(
        LocalDateTime timestamp,
        int status,
        String message,
        String path,
        T data          // Tự động ẩn khỏi JSON nếu bằng null (VD: API Delete)
) {
    // 1. Dùng khi thành công và CÓ dữ liệu trả về (GET, POST, PUT/PATCH)
    public static <T> ApiResponse<T> success(HttpStatus httpStatus, String message, String path, T data) {
        return new ApiResponse<>(
                LocalDateTime.now(),
                httpStatus.value(),
                message,
                path,
                data
        );
    }

    // 2. Dùng khi thành công nhưng KHÔNG có dữ liệu trả về (DELETE)
    public static <T> ApiResponse<T> success(HttpStatus httpStatus, String message, String path) {
        return new ApiResponse<>(
                LocalDateTime.now(),
                httpStatus.value(),
                message,
                path,
                null
        );
    }
}
