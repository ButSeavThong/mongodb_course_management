package micro.mongo_dev.model;

import lombok.Data;
import lombok.NoArgsConstructor;
import org.bson.types.Decimal128;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.List;
@Data
@Document(collection = "courses" )
@NoArgsConstructor
public class Course {

    @Id
    private String id;

    private String title;

    private Decimal128 price;

    private String description;

    List<String> categories;
}