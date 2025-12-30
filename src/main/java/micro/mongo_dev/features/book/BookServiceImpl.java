package micro.mongo_dev.features.book;

import lombok.RequiredArgsConstructor;
import micro.mongo_dev.features.book.dto.BookRequest;
import micro.mongo_dev.features.book.dto.BookResponse;
import micro.mongo_dev.features.book.dto.BookUpdateRequest;
import micro.mongo_dev.maper.BookMapper;
import micro.mongo_dev.model.Book;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;
    private final BookMapper bookMapper;

    @Override
    public BookResponse createBook(BookRequest bookRequest) {
        if (bookRequest == null) {
            return null;
        }
        if(bookRepository.existsByTitle(bookRequest.title())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Title already exists");
        }

        if(bookRepository.existsByIsbn(bookRequest.isbn())){
            throw new ResponseStatusException(HttpStatus.CONFLICT, "ISBN already exists");
        }

        Book book = new Book();
        book.setUuid(UUID.randomUUID().toString());
        book.setTitle(bookRequest.title());
        book.setIsbn(bookRequest.isbn());
        book.setAuthor(bookRequest.author());
        book.setImageUrl(bookRequest.imageUrl());

        System.out.println("UUID : "+ book.getUuid());

        Book saved = bookRepository.save(book);
        return bookMapper.toBookResponse(saved);
    }

    @Override
    public BookResponse findBookByUuid(String uuid) {
        Book book = bookRepository.findByUuid(uuid).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found")
        );
        return bookMapper.toBookResponse(book);
    }

    @Override
    public Page<BookResponse> findAllBooks(int page, int size) {
        Sort sort = Sort.by(Sort.Direction.ASC, "title");
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<Book> books = bookRepository.findAll(pageable);
        return books.map(bookMapper::toBookResponse);
    }

    @Override
    public void updateBookByUuid(String uuid, BookUpdateRequest bookRequest) {

        Book book = bookRepository.findByUuid(uuid)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found")
                );

        bookMapper.updateBookpPatially(bookRequest, book);

        bookRepository.save(book); // 🔥 REQUIRED
    }


    @Override
    public void deleteBookByUuid(String uuid) {
            Book book = bookRepository.findByUuid(uuid).orElseThrow(
                    ()->new ResponseStatusException(HttpStatus.NOT_FOUND, "Book not found")
            );
            bookRepository.delete(book);
    }
}
