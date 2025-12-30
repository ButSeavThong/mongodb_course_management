package micro.mongo_dev.features.book;

import micro.mongo_dev.model.Book;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface BookRepository extends MongoRepository<Book, String> {
    Optional<Book> findByUuid(String uuid);
    boolean existsByUuid(String uuid);
    boolean existsByTitle(String title);
    boolean existsByIsbn(String isbn);
}
