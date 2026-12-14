
package com.ridehailing.model.user;

import java.util.Objects;

import com.ridehailing.model.common.Location;

public abstract class User {

    private final String id;
    private final String name;
    private final String phone;

    private Location location;

    private int ratingCount;
    private int ratingTotal;

    // Normal constructor
    protected User(
            String id,
            String name,
            String phone,
            Location location) {

        this(id, name, phone, location, 0, 0);
    }

    // Constructor supporting historical ratings
    protected User(
            String id,
            String name,
            String phone,
            Location location,
            int ratingCount,
            int ratingTotal) {

        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Invalid user ID");
        }

        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException(
                    "Name cannot be empty");
        }

        if (phone == null ||
                !phone.matches("\\+91 \\d{5} \\d{5}")) {
            throw new IllegalArgumentException(
                    "Phone must follow +91 98401 23456 format");
        }

        Objects.requireNonNull(location, "Location cannot be null");

        if (ratingCount < 0 || ratingTotal < 0 ||
                ratingTotal > ratingCount * 5 ||
                (ratingCount == 0 && ratingTotal != 0)) {
            throw new IllegalArgumentException(
                    "Invalid historical ratings");
        }

        this.id = id;
        this.name = name;
        this.phone = phone;
        this.location = location;
        this.ratingCount = ratingCount;
        this.ratingTotal = ratingTotal;
    }

    public abstract String getRole();

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getPhone() {
        return phone;
    }

    public Location getLocation() {
        return location;
    }

    protected final void moveTo(Location newLocation) {
        this.location = Objects.requireNonNull(newLocation);
    }

    public void receiveRating(int stars) {

        if (stars < 1 || stars > 5) {
            throw new IllegalArgumentException(
                    "Rating must be between 1 and 5");
        }

        ratingTotal += stars;
        ratingCount++;
    }

    public double getAverageRating() {

        if (ratingCount == 0) {
            return 0.0;
        }

        return (double) ratingTotal / ratingCount;
    }

    public int getRatingCount() {
        return ratingCount;
    }

    public int getRatingTotal() {
        return ratingTotal;
    }

    @Override
    public final boolean equals(Object obj) {

        if (this == obj) return true;

        if (!(obj instanceof User)) return false;

        User other = (User) obj;

        return id.equals(other.id);
    }

    @Override
    public final int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {

        return "ID: " + id
                + ", Name: " + name
                + ", Phone: " + phone
                + ", Role: " + getRole()
                + ", Location: " + location;
    }
}
