package enums;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum Product {

    BACKPACK("sauce-labs-backpack", "Sauce Labs Backpack"),
    BIKE_LIGHT("sauce-labs-bike-light", "Sauce Labs Bike Light"),
    BOLT_T_SHIRT("sauce-labs-bolt-t-shirt", "Sauce Labs Bolt T-Shirt"),
    FLEECE_JACKET("sauce-labs-fleece-jacket", "Sauce Labs Fleece Jacket"),
    ONESIE("sauce-labs-onesie", "Sauce Labs Onesie"),
    T_SHIRT_RED("test.allthethings()-t-shirt-(red)",
            "Test.allTheThings() T-Shirt (Red)");

    @Override
    public String toString() {
        return displayName;
    }

    private final String itemId;
    private final String displayName;
}
