package io.github.nathanjrussell.vehicles.engines.enums.fuel_power;

/**
 * Enum representing different types of fuel used in combustion engines.
 */
public enum FuelTypes {
    //something is missing here
    DIESEL("Diesel", "Diesel powered engine"),
    ;

    private final String fuelType;
    private final String description;

    FuelTypes(String fuelType, String description) {
        this.fuelType = fuelType;
        this.description = description;
    }

    //a few things are missing here

     public String toString() { return fuelType; }

}
