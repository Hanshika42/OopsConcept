Chennai Ride-Hailing System
Project Overview

A Java-based ride-hailing application designed around Chennai's locations, customers, captains, vehicles, ride bookings, payments and fare calculations.

Technologies
Java
Object-Oriented Programming
Collections Framework
Java Exception Handling
Java Time API
Project Modules
1. Model
Common: Money, Location, ServiceArea, ChennaiPlaces
User: Customer, Captain, User
Vehicle: Bike, Auto, Cab, VehicleType
Ride: Ride, RideRequest, RideStatus, RideRating
Discount: Coupon, CouponStatus, DiscountType
2. Payment
Payment
PaymentMethod
PaymentStatus
3. Services
RideService
RideMatchingService
RideLifecycleService
RideCancellationService
FareCalculator
PaymentService
CouponService
RatingService
4. Exception Handling

Custom exceptions for booking, payments, captain availability, ride status and service-area validation.

5. Notifications

Ride event notifications and lifecycle updates.

6. Testing

Location, Money, Vehicle and milestone tests.

How to Run
Windows
bash
.\build.bat

Linux / macOS
bash
chmod +x build.sh
./build.sh

Application Entry Point

com.ridehailing.app.Main

Project Status

Core domain models and service modules are implemented. Compilation, integration testing and application-level verification are pending.