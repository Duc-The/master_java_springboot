package master_backend.service;

import master_backend.dto.request.UserRq;
import master_backend.dto.response.UserRp;

import java.util.List;

public interface UserService {
    void create(UserRq rq);
    void update(String id, UserRq rq);

    List<UserRp> getAllUsers();

    void deleteById(String id);
}
