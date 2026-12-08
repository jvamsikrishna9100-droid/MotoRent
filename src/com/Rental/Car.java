package com.Rental;

public class Car extends Vehical {

	public double maintenancecharge = 500.00;

	public Car(int vid, String brand, double drc) {
		super(vid, brand, drc);
	}

	@Override
	public double calculateRentalCost(int days) {
		return (getdailyRentalCost() * days) + maintenancecharge;
	}

}
