package org.example;

public class Car {

      // attaributes
      private String carId;

      private String brand;

      private String model;

      private double basePricePerDay;

      private boolean isAvailable;

      // constructor
    public Car(String brand, double basePricePerDay, String carId,  String model) {
        this.brand = brand;
        this.basePricePerDay = basePricePerDay;
        this.carId = carId;
        this.model = model;
        this.isAvailable = true;
    }
    // getter method
    public double getBasePricePerDay() {
        return basePricePerDay;
    }

    public String getBrand() {
        return brand;
    }

    public String getCarId() {
        return carId;
    }
    public String getModel() {
        return model;
    }
    public double calculatePrice(int rentalDays){
        return basePricePerDay * rentalDays;
    }

    public boolean isAvailable() {
        return isAvailable;
    }

    public void rent(){
        isAvailable = false;
    }
    public void returnCar(){
        isAvailable = true;
    }
}
