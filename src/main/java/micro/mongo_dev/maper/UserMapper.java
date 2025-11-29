package micro.mongo_dev.maper;

import micro.mongo_dev.dto.CreateUserRequest;
import micro.mongo_dev.dto.UpdateUserRequest;
import micro.mongo_dev.dto.UserResponse;
import micro.mongo_dev.model.User;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface UserMapper {


    UserResponse toUserResponse(User user);

    User toUser(CreateUserRequest createUserRequest);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toUserPatially(UpdateUserRequest updateUserRequest,
                        @MappingTarget User user);
}
