package micro.mongo_dev.maper;

import micro.mongo_dev.dto.CourseResponse;
import micro.mongo_dev.dto.CreateCourseRequest;
import micro.mongo_dev.dto.UpateCourseRequest;
import micro.mongo_dev.model.Course;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface CourseMapper {

    /**
     * DTO -> Model
     * Model -> DTO
     * return type is type that we want map to
     * parametr is source data ( data use to map )
     */

    CourseResponse toCourseResponse(Course course);

    Course toCourse(CreateCourseRequest createCourseRequest);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void toCoursePatially(UpateCourseRequest upateCourseRequest,
                         @MappingTarget Course course
                          );
}
