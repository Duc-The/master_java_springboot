package master_backend.controller;


import lombok.RequiredArgsConstructor;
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
    public ResponseEntity<List<UserResponse>> getUser(){
        return new ResponseEntity<>(userService.getAllUsers(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody UserRequest rq) {
        userService.create(rq);
        return new ResponseEntity<>("Tạo tài khoản thành công", HttpStatus.CREATED);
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
