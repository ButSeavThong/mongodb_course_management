package micro.mongo_dev.dto;

public record CreateUserRequest(
        String username,
        String gender,
        String email,
        String phone
) {
}
