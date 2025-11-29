package micro.mongo_dev.service;

import micro.mongo_dev.dto.CreateUserRequest;
import micro.mongo_dev.dto.UpdateUserRequest;
import micro.mongo_dev.dto.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse createUser(CreateUserRequest createUserRequest);
    UserResponse updateUserById(String id,UpdateUserRequest updateUserRequest);
    void deleteUserById(String id);
    UserResponse getUserById(String id);

    List<UserResponse> findAllUser();
}
