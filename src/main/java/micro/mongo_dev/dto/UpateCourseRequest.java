package micro.mongo_dev.dto;

import org.bson.types.Decimal128;

import java.util.List;

public record UpateCourseRequest(
        String title,
        Decimal128 price,
        String description,
        List<String> categories
) {}
