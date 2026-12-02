package master_backend.service.impl;

import lombok.RequiredArgsConstructor;
import master_backend.dto.record.UserRequest;
import master_backend.dto.record.UserResponse;
import master_backend.dto.request.UserRq;
import master_backend.entity.User;
import master_backend.mapper.UserMapper;
import master_backend.repository.UserRepository;
import master_backend.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public void create(UserRequest rq) {
        userRepository.save(userMapper.toEntity(rq));
    }

    @Override
    public void update(String id, UserRequest rq) {
        User userUpdate = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tài khoản không tồn tại!"));
        userMapper.updateUserFromRequest(rq, userUpdate);
        userRepository.save(userUpdate);
    }

    @Override
    public List<UserResponse> getAllUsers() {
        List<User> userList = userRepository.findAll();
        return userList.stream().map(userMapper::toResponse).toList();
    }

    @Override
    public void deleteById(String id) {
        userRepository.deleteById(id);
    }
}
