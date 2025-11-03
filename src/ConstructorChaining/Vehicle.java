package ConstructorChaining;

public class Vehicle {

    String brand;
    int speed;

    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
        System.out.println("Vehicle constructor called");
    }
    void displayInfo() {
        System.out.println("Brand: "+brand);
        System.out.println("Speed: "+speed +" km/h");
    }
}
class Car extends Vehicle {
    int seat;
    String fuelType;

    Car(String brand,int speed,int seat,String fuelType) {
        super(brand, speed);
        this.seat = seat;
        this.fuelType = fuelType;
        System.out.println("Car constructor called");
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("Seat: "+seat);
        System.out.println("fuelType: "+fuelType);
    }
}
class ElectricCar extends Car {
    int batteryCapacity;
    int range;

    ElectricCar(String brand,int speed,int seat,String fuelType,int batteryCapacity,int range) {
        super(brand, speed, seat, fuelType);
        this.batteryCapacity = batteryCapacity;
        this.range = range;
        System.out.println("ElectricCar constructor called");
    }

    @Override
    void displayInfo() {
        super.displayInfo();
        System.out.println("BatteryCapacity: "+batteryCapacity);
        System.out.println("Range: "+range +" km/h");
    }
}
class ConChain {

    public static void main(String[] args) {

        ElectricCar eCar = new ElectricCar("Tesla",250,4,"Diesel",20000,500);
        eCar.displayInfo();
    }
}