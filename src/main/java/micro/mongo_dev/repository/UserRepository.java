package micro.mongo_dev.repository;

import micro.mongo_dev.filter.FilterableRepository;
import micro.mongo_dev.model.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;

import java.util.List;

public interface UserRepository extends MongoRepository<User, String>, FilterableRepository<User> {
    boolean existsByEmail(String email);
    boolean existsByUsername(String username);

    @Query("{username: {$eq:  ?0, $options: 'i'}}")
    List<User> filterByUserName(String username);

    @Query("{gender:  {$eq:  ?0}}")
    List<User> filterByGender(String gender);

}
