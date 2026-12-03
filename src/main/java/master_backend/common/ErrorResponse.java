package master_backend.common;


import com.fasterxml.jackson.annotation.JsonInclude;
import master_backend.exception.ErrorCode;

import java.time.LocalDateTime;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record ErrorResponse(
        LocalDateTime timestamp,
        int status,
        String error,
        String message,
        String path,
        Map<String, String> errors
) {
    // Khởi tạo nhanh từ ErrorCode
    public static ErrorResponse of(ErrorCode errorCode, String path) {
        return new ErrorResponse(
                LocalDateTime.now(),
                errorCode.getHttpStatus().value(),
                errorCode.getHttpStatus().getReasonPhrase(),
                errorCode.getMessage(),
                path,
                null
        );
    }

    // Khởi tạo cho lỗi Validation kèm danh sách field lỗi.
    public static ErrorResponse ofValidation(ErrorCode errorCode, String path, Map<String, String> errors) {
        return new ErrorResponse(
                LocalDateTime.now(),
                errorCode.getHttpStatus().value(),
                errorCode.getHttpStatus().getReasonPhrase(),
                errorCode.getMessage(),
                path,
                errors
        );
    }
}
