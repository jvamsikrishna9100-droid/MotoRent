package com.Rental;

public class Bike extends Vehical {

	private double maintenancecharge = 200;

	public Bike(int vid, String brand, double drc) {
		super(vid, brand, drc);
	}

	@Override
	public double calculateRentalCost(int days) {
		return (getdailyRentalCost() * days) + maintenancecharge;
	}

}
