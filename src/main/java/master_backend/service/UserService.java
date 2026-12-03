package master_backend.service;

import master_backend.dto.record.UserRequest;
import master_backend.dto.record.UserResponse;
import master_backend.dto.request.UserRq;


import java.util.List;

public interface UserService {
    UserResponse create(UserRequest rq);
    void update(String id, UserRequest rq);

    List<UserResponse> getAllUsers();

    void deleteById(String id);
}
