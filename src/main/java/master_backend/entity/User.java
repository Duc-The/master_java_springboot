package master_backend.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "tl_users")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(name = "full_name")
    private String name;

    private String address;

    @Column(name = "phone_number", length = 12, unique = true)
    private String phone;

    private String email;

    @Column(name = "username", unique = true)
    private String username;

    @Column(name = "password")
    private String password;


}
