package micro.mongo_dev.service;

import lombok.RequiredArgsConstructor;
import micro.mongo_dev.dto.CreateUserRequest;
import micro.mongo_dev.dto.FilterDto;
import micro.mongo_dev.dto.UpdateUserRequest;
import micro.mongo_dev.dto.UserResponse;
import micro.mongo_dev.filter.FilteringFactory;
import micro.mongo_dev.maper.UserMapper;
import micro.mongo_dev.model.User;
import micro.mongo_dev.repository.UserRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImplementation implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public Page<UserResponse> filterUsers(FilterDto filterDto, int page, int size) {
        Sort sort = Sort.by(Sort.Direction.ASC, "username");
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<User> filterUsers = userRepository.findAllWithFilter(User.class,
                FilteringFactory.parseFromParams(filterDto.filter(),User.class), pageable);
        return filterUsers.map(userMapper::toUserResponse);
    }

    @Override
    public UserResponse createUser(CreateUserRequest createUserRequest) {
        if(userRepository.existsByEmail(createUserRequest.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
        }
        if(userRepository.existsByUsername(createUserRequest.username())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already exists");
        }
        // map create request to user model;
        User user = userMapper.toUser(createUserRequest);
        user = userRepository.save(user);
        return userMapper.toUserResponse(user);
    }

    @Override
    public UserResponse updateUserById(String id,UpdateUserRequest updateUserRequest) {
        User user = userRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        userMapper.toUserPatially(updateUserRequest, user);
        return userMapper.toUserResponse(user);
    }

    @Override
    public void deleteUserById(String id) {
        User user = userRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        userRepository.delete(user);

    }

    @Override
    public UserResponse getUserById(String id) {
        User user = userRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        return userMapper.toUserResponse(user);
    }

    @Override
    public Page<UserResponse> findAllUser(int page, int size) {
        Sort sort = Sort.by(Sort.Direction.ASC, "username");
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<User> users = userRepository.findAll(pageable);
        return users.map(userMapper::toUserResponse);
    }
}
