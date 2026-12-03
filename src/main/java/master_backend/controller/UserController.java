package master_backend.controller;


import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import master_backend.common.ApiResponse;
import master_backend.dto.record.UserRequest;
import master_backend.dto.record.UserResponse;
import master_backend.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(value = "/api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<UserResponse>>> getUser(HttpServletRequest request){
        List<UserResponse> user = userService.getAllUsers();
        return ResponseEntity.ok(
                ApiResponse.success(
                        HttpStatus.OK,
                        "Lấy danh sách tài khoản thành công!",
                        request.getRequestURI(),
                        user
                )
        );
    }

    @PostMapping
    public ResponseEntity<ApiResponse<UserResponse>> createUser(@Valid @RequestBody UserRequest rq, HttpServletRequest httpServletRequest) {
        UserResponse userResponse = userService.create(rq);
        return ResponseEntity.ok(
                ApiResponse.success(
                        HttpStatus.CREATED,
                        "Tạo tài khoản thành công",
                        httpServletRequest.getRequestURI(),
                        userResponse
                )
        );
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUserById(@PathVariable("id") String id) {
        userService.deleteById(id);
        return new ResponseEntity<>("Xóa tài khoản thành công", HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateUser(@PathVariable("id") String id, @RequestBody UserRequest rq){
        userService.update(id, rq);
        return new ResponseEntity<>("Cập nhật tài khoản thành công!", HttpStatus.OK);
    }
}
