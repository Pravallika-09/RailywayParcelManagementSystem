package com.rpms;

public class ExpressParcel extends Parcel{

	

	public ExpressParcel(int pid, Customer sender, Customer receiver, double weight, double distance, String status,
			double charges, String sourceStation, String destinationStation, String currentLocation) {
		super(pid, sender, receiver, weight, distance, status, charges, sourceStation, destinationStation, currentLocation);
		// TODO Auto-generated constructor stub
	}

	@Override
	public double calculateCharges() {
		double charges=(getWeight()*8)+(getDistance()*2);
		return charges;
	}

}
