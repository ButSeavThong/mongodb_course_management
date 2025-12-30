package micro.mongo_dev.maper;

import micro.mongo_dev.features.book.dto.BookRequest;
import micro.mongo_dev.features.book.dto.BookResponse;
import micro.mongo_dev.features.book.dto.BookUpdateRequest;
import micro.mongo_dev.model.Book;
import org.mapstruct.BeanMapping;
import org.mapstruct.Mapper;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

@Mapper(componentModel = "spring")
public interface BookMapper {

    BookResponse toBookResponse(Book book);

    Book toBook(BookRequest bookRequest);

    @BeanMapping(nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)
    void updateBookpPatially(BookUpdateRequest updateRequest, @MappingTarget Book book);
}
