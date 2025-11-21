package micro.mongo_dev.service;

import micro.mongo_dev.dto.CourseResponse;
import micro.mongo_dev.dto.CreateCourseRequest;
import micro.mongo_dev.dto.UpateCourseRequest;

import java.util.List;

public interface CourseService {
    CourseResponse createCourse(CreateCourseRequest courseRequest);
    CourseResponse getCourseById(String id);
    List<CourseResponse> findAllCourses();
    CourseResponse updatCourseById(String id, UpateCourseRequest courseRequest );
    void deleteCourseById(String id);
}
