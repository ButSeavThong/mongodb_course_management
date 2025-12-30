package micro.mongo_dev.features.book.dto;

public record BookUpdateRequest(
        String title,
        String isbn,
        String author,
        String imageUrl
) {
}
