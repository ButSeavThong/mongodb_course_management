package micro.mongo_dev.features.book.dto;

public record BookResponse(
        String title,
        String isbn,
        String author,
        String imageUrl
) {
}
