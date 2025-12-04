package products;

import lombok.Getter;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder
abstract public class Product {
    private final String id;
    private final String description;
}
