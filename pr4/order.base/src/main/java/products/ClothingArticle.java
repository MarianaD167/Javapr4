package products;

import lombok.Getter;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder
public class ClothingArticle extends Product {
    private final String type;
    private final String brand;
    private final String model;
}
