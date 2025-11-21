package micro.mongo_dev.controller;

import lombok.RequiredArgsConstructor;
import micro.mongo_dev.dto.CourseResponse;
import micro.mongo_dev.dto.CreateCourseRequest;
import micro.mongo_dev.dto.UpateCourseRequest;
import micro.mongo_dev.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/courses")
@RequiredArgsConstructor
public class Controller {
    private final CourseService courseService;

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public List<CourseResponse> findAllCourses() {
        return courseService.findAllCourses();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CourseResponse createCourse(@RequestBody CreateCourseRequest createCourseRequest) {
        return courseService.createCourse(createCourseRequest);
    }

    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/id/{id}")
    public CourseResponse getCourse(@PathVariable  String id) {
        return courseService.getCourseById(id);
    }


    @PatchMapping("/id/{id}")
    @ResponseStatus(HttpStatus.OK)
    public CourseResponse updateCourseById(@PathVariable String id, @RequestBody UpateCourseRequest upateCourseRequest) {
        return courseService.updatCourseById(id, upateCourseRequest);
    }


    @DeleteMapping("/id/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCourseById(@PathVariable String id) {
        courseService.deleteCourseById(id);
    }
}
