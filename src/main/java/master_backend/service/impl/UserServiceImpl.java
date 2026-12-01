package master_backend.service.impl;

import lombok.RequiredArgsConstructor;
import master_backend.dto.request.UserRq;
import master_backend.dto.response.UserRp;
import master_backend.entity.User;
import master_backend.repository.UserRepository;
import master_backend.service.UserService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;

    @Override
    public void create(UserRq rq) {
        userRepository.save(User.builder()
                        .name(rq.getName())
                        .email(rq.getEmail())
                        .address(rq.getAddress())
                        .password(rq.getPassword())
                        .phone(rq.getPhone())
                        .username(rq.getUsername())
                .build());
    }

    @Override
    public void update(String id, UserRq rq) {
        Optional<User> user = userRepository.findById(id);
        if (user.isEmpty()) {
            throw new IllegalArgumentException("Tài khoản không tồn tại!");
        }
        User userUpdate = user.get();
        userUpdate.setName(rq.getName());
        userUpdate.setEmail(rq.getEmail());
        userUpdate.setAddress(rq.getAddress());
        userUpdate.setPassword(rq.getPassword());
        userUpdate.setPhone(rq.getPhone());
        userUpdate.setUsername(rq.getUsername());

        userRepository.save(userUpdate);
    }

    @Override
    public List<UserRp> getAllUsers() {
        List<User> userList = userRepository.findAll();
        return userList.stream().map(user -> UserRp.builder()
                .email(user.getEmail())
                .name(user.getName())
                .address(user.getAddress())
                .phone(user.getPhone())
                .id(user.getId())
                .username(user.getUsername())
                .build()).toList();
    }

    @Override
    public void deleteById(String id) {
        userRepository.deleteById(id);
    }
}
