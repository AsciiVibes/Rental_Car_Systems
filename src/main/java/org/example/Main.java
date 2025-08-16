package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

          CarRentalSystem  rentalSystem = new CarRentalSystem();

            Car car1 = new Car("Toyato", 125.0,"C001","Crysta");
            Car car2 = new Car("Hyundai", 150.0,"C002"," Creta ");
            Car car3 = new Car("TATA", 200.0,"C003"," Nexon ");

            rentalSystem.addCar(car1);
            rentalSystem.addCar(car2);
            rentalSystem.addCar(car3);


            rentalSystem.menu();


    }
}