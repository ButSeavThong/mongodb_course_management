package micro.mongo_dev.service;

import micro.mongo_dev.dto.CreateUserRequest;
import micro.mongo_dev.dto.FilterDto;
import micro.mongo_dev.dto.UpdateUserRequest;
import micro.mongo_dev.dto.UserResponse;
import org.springframework.data.domain.Page;

import java.util.List;

public interface UserService {
    UserResponse createUser(CreateUserRequest createUserRequest);
    UserResponse updateUserById(String id,UpdateUserRequest updateUserRequest);
    void deleteUserById(String id);
    UserResponse getUserById(String id);

    Page<UserResponse> findAllUser(int page, int size);

    Page<UserResponse> filterUsers(FilterDto filterDto, int page, int size);
}
