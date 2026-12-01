package master_backend.dto.request;

import jakarta.persistence.Column;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class UserRq {

    private String name;
    private String address;
    private String phone;
    private String email;
    private String username;
    private String password;
}
