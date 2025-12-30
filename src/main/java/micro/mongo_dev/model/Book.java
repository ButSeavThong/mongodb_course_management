package micro.mongo_dev.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

@Document(collection = "books")
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Book {
    @Id
    private String id; // MongoDB internal _id

    @Field("uuid") // Explicitly tell Mongo to save this field
    private String uuid;

    private String title;

    private String author;

    private String isbn;

    private String imageUrl;


}
