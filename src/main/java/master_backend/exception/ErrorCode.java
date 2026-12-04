package master_backend.exception;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public enum ErrorCode {
    // Lỗi hệ thống & Chung
    UNCATEGORIZED_EXCEPTION("Đã xảy ra lỗi hệ thống, vui lòng thử lại sau!", HttpStatus.INTERNAL_SERVER_ERROR),
    VALIDATION_FAILED("Dữ liệu đầu vào không hợp lệ", HttpStatus.BAD_REQUEST),

    // Lỗi nghiệp vụ
    USER_NOT_FOUND("Tài khoản không tồn tại!", HttpStatus.NOT_FOUND),
    PRODUCT_NOT_FOUND("Sản phẩm không tồn tại!", HttpStatus.NOT_FOUND),
    USERNAME_ALREADY_EXISTS("Tên đăng nhập đã tồn tại trong hệ thống!", HttpStatus.BAD_REQUEST),
    PHONE_ALREADY_EXISTS("Số điện thoại đã được sử dụng!", HttpStatus.BAD_REQUEST),
    UNAUTHENTICATED("Chưa xác thực danh tính", HttpStatus.UNAUTHORIZED),
    UNAUTHORIZED("Bạn không có quyền thực hiện thao tác này", HttpStatus.FORBIDDEN);


    private final String message;
    private final HttpStatus httpStatus;

    ErrorCode(String message, HttpStatus httpStatus) {
        this.message = message;
        this.httpStatus = httpStatus;
    }

}
