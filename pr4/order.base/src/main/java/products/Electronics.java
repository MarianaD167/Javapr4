package products;

import lombok.Getter;
import lombok.experimental.SuperBuilder;

@Getter
@SuperBuilder
public class Electronics extends Product {
    private final String appliance;
    private final String issuer;
    private final String model;
}
