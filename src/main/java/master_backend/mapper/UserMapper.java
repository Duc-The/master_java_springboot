package master_backend.mapper;


import master_backend.dto.record.UserRequest;
import master_backend.dto.record.UserResponse;
import master_backend.entity.User;
import org.mapstruct.*;

@Mapper(componentModel = "spring")
public interface UserMapper {

    @Mapping(source = "name", target = "fullName")
    UserResponse toResponse(User user);


    User toEntity(UserRequest request);


    // Request --> Cập nhật ghi đè vào Entity đã có
    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    @Mapping(target = "id", ignore = true) // Tuyệt đối không cho phép ghi đè id.
    void updateUserFromRequest(UserRequest request, @MappingTarget User user);

}
