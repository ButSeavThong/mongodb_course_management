package micro.mongo_dev.dto;

public record UpdateUserRequest(
        String username,
        String gender,
        String email,
        String phone
) {
}
