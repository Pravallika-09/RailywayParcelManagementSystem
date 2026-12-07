package com.rpms;

public class NormalParcel extends Parcel{

	
	public NormalParcel(int pid, Customer sender, Customer receiver, double weight, double distance, String status,
			double charges, String sourceStation, String destinationStation, String currentLocation) {
		super(pid, sender, receiver, weight, distance, status, charges, sourceStation, destinationStation, currentLocation);
		// TODO Auto-generated constructor stub
	}

	@Override
	public double calculateCharges() {
		double charges=(getWeight()*5)+(getDistance()*1);
		return charges;
	}

}
