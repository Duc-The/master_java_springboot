package master_backend.dto.record;

public record UserRequest(
        String name,
        String address,
        String phone,
        String password,
        String username,
        String email
) {
}
