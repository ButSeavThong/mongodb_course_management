package micro.mongo_dev.repository;

import micro.mongo_dev.model.Course;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.Optional;

public interface CourseRepository extends MongoRepository<Course, String> {

    @Query("{ 'title' : { $regex: ?0, $options: 'i' } }")
    Optional<Course> findByTitleRegex(String title);



}
