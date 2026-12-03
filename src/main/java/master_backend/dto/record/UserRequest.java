package master_backend.dto.record;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.Locale;

public record UserRequest(
        @NotBlank(message = "Họ và tên không được để trống")
        String name,


        String address,

        @NotBlank(message = "Số điện thoại không được để trống")
        @Pattern(regexp = "^(0|\\+84)[0-9]{9}$", message = "Số điện thoại không đúng định dạng Việt Nam")
        String phone,

        @NotBlank(message = "Mật khẩu không được để trống")
        @Size(min = 6, message = "Mật khẩu tối thiểu là 6 ký tự")
        String password,

        @NotBlank(message = "Tên đăng nhập không được để trông!")
        @Size(min = 4, max = 30, message = "Tên đăng nhập phải dài từ 4 đến 30 kí tự")
        String username,

        @Email(message = "Email không đúng định dạng")
        String email
) {

    // compact construct: để chuẩn hóa dữ liệu đầu vào
    public UserRequest {
        username = username.trim().toLowerCase();
        name = name.trim();
        phone = phone.trim();
    }
}
