package master_backend.dto.record;

public record UserResponse(
        String id,
        String email,
        String address,
        String phone,
        String username,
        String fullName
) {
}
