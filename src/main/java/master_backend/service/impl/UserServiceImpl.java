package master_backend.service.impl;

import lombok.RequiredArgsConstructor;
import master_backend.dto.record.UserRequest;
import master_backend.dto.record.UserResponse;
import master_backend.dto.request.UserRq;
import master_backend.entity.User;
import master_backend.exception.AppException;
import master_backend.exception.ErrorCode;
import master_backend.mapper.UserMapper;
import master_backend.repository.UserRepository;
import master_backend.service.UserService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    @Transactional(rollbackFor = Exception.class)
    public UserResponse create(UserRequest rq) {
        // check user name
        Optional<User> userByUserName = userRepository.findByUsername(rq.username());
        if(userByUserName.isPresent()) {
            throw new AppException(ErrorCode.USERNAME_ALREADY_EXISTS);
        }

        // check phone
        Optional<User> userByPhone = userRepository.findByPhone(rq.phone());
        if(userByPhone.isPresent()) {
            throw new AppException(ErrorCode.PHONE_ALREADY_EXISTS);
        }

        User user = userRepository.save(userMapper.toEntity(rq));
        return userMapper.toResponse(user);
    }

    @Override
    public void update(String id, UserRequest rq) {
        User userUpdate = userRepository.findById(id)
                .orElseThrow(() -> new AppException(ErrorCode.USER_NOT_FOUND));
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
