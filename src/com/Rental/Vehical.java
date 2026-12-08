package com.Rental;

public abstract class Vehical {

	private int vehicleId;
	private String brand;
	private double dailyRentalCost;

	public Vehical(int vid, String brand, double drc) {

		this.vehicleId = vid;
		this.brand = brand;
		this.dailyRentalCost = drc;

	}

	public abstract double calculateRentalCost(int days);

	public void displaydetails() {
		System.out.println("VehicalId is : " + vehicleId);
		System.out.println("Vehicle Brand is : " + brand);
		System.out.println("Vehicle Daily Rental Cost : " + dailyRentalCost);

	}

	public double getdailyRentalCost() {
		return dailyRentalCost;

	}

}
