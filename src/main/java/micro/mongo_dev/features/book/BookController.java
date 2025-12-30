package micro.mongo_dev.features.book;

import lombok.RequiredArgsConstructor;
import micro.mongo_dev.features.book.dto.BookRequest;
import micro.mongo_dev.features.book.dto.BookResponse;
import micro.mongo_dev.features.book.dto.BookUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/books")
public class BookController {
    private final BookService bookService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BookResponse createBook(@RequestBody BookRequest bookRequest) {
       return  bookService.createBook(bookRequest);
    }

    @GetMapping
    @ResponseStatus(HttpStatus.OK)
    public Page<BookResponse> getBooks(@RequestParam(required = false, defaultValue = "0") int page,
                                       @RequestParam(required = false, defaultValue = "10") int size) {
        return bookService.findAllBooks(page, size);
    }
    @GetMapping("/{uuid}")
    @ResponseStatus(HttpStatus.OK)
    public BookResponse getBookByUuid( @PathVariable String uuid) {
        return bookService.findBookByUuid(uuid);
    }

    @PatchMapping("{uuid}")
    @ResponseStatus(HttpStatus.OK)
    public void updateBookByUuid( @PathVariable String uuid, @RequestBody BookUpdateRequest bookRequest) {
     bookService.updateBookByUuid(uuid, bookRequest);
    }

    @DeleteMapping("/{uuid}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBookByUuid( String uuid) {
        bookService.deleteBookByUuid(uuid);
    }
}
