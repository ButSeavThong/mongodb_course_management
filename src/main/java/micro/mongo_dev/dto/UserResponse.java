package micro.mongo_dev.dto;

public record UserResponse(
    String id,
    String username,
    String gender,
    String email,
    String phone
) {
}
