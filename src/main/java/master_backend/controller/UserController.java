package master_backend.controller;


import lombok.RequiredArgsConstructor;
import master_backend.dto.request.UserRq;
import master_backend.dto.response.UserRp;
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
    public ResponseEntity<List<UserRp>> getUser(){
        return new ResponseEntity<>(userService.getAllUsers(), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<String> createUser(@RequestBody UserRq rq) {
        userService.create(rq);
        return new ResponseEntity<>("Tạo tài khoản thành công", HttpStatus.CREATED);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteUserById(@PathVariable("id") String id) {
        userService.deleteById(id);
        return new ResponseEntity<>("Xóa tài khoản thành công", HttpStatus.NO_CONTENT);
    }

    @PutMapping("/{id}")
    public ResponseEntity<String> updateUser(@PathVariable("id") String id, @RequestBody UserRq rq){
        userService.update(id, rq);
        return new ResponseEntity<>("Cập nhật tài khoản thành công!", HttpStatus.NO_CONTENT);
    }
}
