package micro.mongo_dev.service;

import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import micro.mongo_dev.dto.CourseResponse;
import micro.mongo_dev.dto.CreateCourseRequest;
import micro.mongo_dev.dto.UpateCourseRequest;
import micro.mongo_dev.maper.CourseMapper;
import micro.mongo_dev.model.Course;
import micro.mongo_dev.repository.CourseRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor

public class CourseServiceImplementation implements CourseService {
    private final CourseRepository courseRepository;
    private final CourseMapper courseMapper;
    @Override
    public CourseResponse createCourse(CreateCourseRequest courseRequest) {
        if(courseRepository.findByTitleRegex(courseRequest.title()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Course already exists");
        }
        Course course = new Course();
        course.setTitle(courseRequest.title());
        course.setPrice(courseRequest.price());
        course.setDescription(courseRequest.description());
        course.setCategories(courseRequest.categories());
        course = courseRepository.save(course);
        return courseMapper.toCourseResponse(course);
    }

    @Override
    public CourseResponse getCourseById(String id) {
        Course course = courseRepository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found !"));
        return courseMapper.toCourseResponse(course);
    }

    @Override
    public List<CourseResponse> findAllCourses() {
        List<Course> courses = courseRepository.findAll();
        return courses.stream().map(courseMapper::toCourseResponse).collect(Collectors.toList());
    }


    @Override
    public CourseResponse updatCourseById(String id, UpateCourseRequest courseRequest) {
        Course course = courseRepository.findById(id).orElseThrow(()->
                new ResponseStatusException(HttpStatus.NOT_FOUND, "Course not found !"));
        courseMapper.toCoursePatially(courseRequest, course);
        course = courseRepository.save(course);
        return courseMapper.toCourseResponse(course) ;
    }


    @Override
    public void deleteCourseById(String id) {
        courseRepository.deleteById(id);
    }
}
