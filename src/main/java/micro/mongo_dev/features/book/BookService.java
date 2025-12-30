package micro.mongo_dev.features.book;

import micro.mongo_dev.features.book.dto.BookRequest;
import micro.mongo_dev.features.book.dto.BookResponse;
import micro.mongo_dev.features.book.dto.BookUpdateRequest;
import org.springframework.data.domain.Page;


public interface BookService {

    BookResponse createBook(BookRequest bookRequest);
    BookResponse findBookByUuid(String uuid);
    Page<BookResponse> findAllBooks(int page, int size);
    void updateBookByUuid(String uuid, BookUpdateRequest bookRequest);
    void deleteBookByUuid(String uuid);

}
