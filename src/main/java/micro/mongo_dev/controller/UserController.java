package micro.mongo_dev.controller;

import lombok.RequiredArgsConstructor;
import micro.mongo_dev.dto.CreateUserRequest;
import micro.mongo_dev.dto.FilterDto;
import micro.mongo_dev.dto.UpdateUserRequest;
import micro.mongo_dev.dto.UserResponse;
import micro.mongo_dev.service.UserService;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public UserResponse createUser(@RequestBody CreateUserRequest createUserRequest) {
        return userService.createUser(createUserRequest);
    }

    @GetMapping("/id/{id}")
    @ResponseStatus(HttpStatus.OK)
    public UserResponse getUserById(@PathVariable  String id) {
        return userService.getUserById(id);
    }

    @PatchMapping("/id/{id}")
    @ResponseStatus(HttpStatus.OK)
    public UserResponse updateUserById(@PathVariable String id, @RequestBody UpdateUserRequest updateUserRequest) {
        return userService.updateUserById(id, updateUserRequest);
    }

    @DeleteMapping("/id/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteUserById(@PathVariable String id) {
        userService.deleteUserById(id);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<UserResponse> findAllUsers(@RequestParam(required = false, defaultValue = "0") int page,
                                           @RequestParam(required = false, defaultValue = "10") int size

                                           ) {
        return userService.findAllUser(page, size);
    }

    @GetMapping("/filter")
    public Page<UserResponse> filterUsers(@RequestBody FilterDto filterDto,
                                          @RequestParam(required = false, defaultValue = "0") int page,
                                          @RequestParam(required = false, defaultValue = "10") int size) {
        return  userService.filterUsers(filterDto,page, size);

    }
}
