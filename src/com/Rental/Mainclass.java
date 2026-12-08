package com.Rental;

public class Mainclass {

	public static void main(String[] args) {

		// Creating Car object
		Car c = new Car(101, "Maruti Suzuki", 2000.00);

		// Creating Bike object
		Bike b = new Bike(102, "Ronin", 800.00);

		int days = 5;

		System.out.println("===== CAR DETAILS =====");

		c.displaydetails();

		System.out.println("Rental Days: " + days);
//		System.out.println("maintanance Charge is :" +maintenancecharge);

		System.out.println("Total Rental Cost: ₹" + c.calculateRentalCost(days));

		System.out.println("\n===== BIKE DETAILS =====");

		b.displaydetails();

		System.out.println("Rental Days: " + days);

		System.out.println("Total Rental Cost: ₹" + b.calculateRentalCost(days));
	}
}