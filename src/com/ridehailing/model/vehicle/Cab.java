
package com.ridehailing.model.vehicle;

public abstract class Cab extends Vehicle {

    public Cab(String registrationNumber, String model) {
        super(registrationNumber, model);
    }

    public Cab(
            String registrationNumber,
            String model,
            String colour) {

        super(registrationNumber, model, colour);
    }

    public abstract int luggageCapacity();

    public final boolean hasAirConditioning() {
        return true;
    }

    @Override
    public double averageSpeedKmph() {
        return 40;
    }

    @Override
    public double peakSpeedKmph() {
        return 32;
    }

    @Override
    public String toString() {
        return super.toString()
                + ", AC: " + hasAirConditioning()
                + ", Luggage Capacity: " + luggageCapacity();
    }
}
