package micro.mongo_dev.features.book.dto;


public record BookRequest(
        String title,
        String isbn,
        String author,
        String imageUrl
) {
}
