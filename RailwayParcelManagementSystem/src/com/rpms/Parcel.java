package com.rpms;

public abstract class Parcel {
	private int pid;
	private Customer sender;
	private Customer receiver;
	private double weight;
	private double distance;
	private String status;
	private double charges;
	private String sourceStation;
	private String destinationStation;
	private String currentLocation;


	public Parcel(int pid, Customer sender, Customer receiver, double weight, double distance, String status,
			double charges, String sourceStation, String destinationStation, String currentLocation) {
		super();
		this.pid = pid;
		this.sender = sender;
		this.receiver = receiver;
		this.weight = weight;
		this.distance = distance;
		this.status = status;
		this.charges = charges;
		this.sourceStation = sourceStation;
		this.destinationStation = destinationStation;
		this.currentLocation = currentLocation;
	}
	public int getPid() {
		return pid;
	}
	public void setPid(int pid) {
		this.pid = pid;
	}
	public Customer getSender() {
		return sender;
	}
	public void setSender(Customer sender) {
		this.sender = sender;
	}
	public Customer getReceiver() {
		return receiver;
	}
	public void setReceiver(Customer receiver) {
		this.receiver = receiver;
	}
	public double getWeight() {
		return weight;
	}
	public void setWeight(double weight) {
		this.weight = weight;
	}
	public double getDistance() {
		return distance;
	}
	public void setDistance(double distance) {
		this.distance = distance;
	}
	public String getStatus() {
		return status;
	}
	public void setStatus(String status) {
		this.status = status;
	}
	public double getCharges() {
		return charges;
	}
	public void setCharges(double charges) {
		this.charges = charges;
	}
	public String getSourceStation() {
		return sourceStation;
	}
	public void setSourceStation(String sourceStation) {
		this.sourceStation = sourceStation;
	}
	public String getDestinationStation() {
		return destinationStation;
	}
	public void setDestinationStation(String destinationStation) {
		this.destinationStation = destinationStation;
	}
	public String getCurrentLocation() {
		return currentLocation;
	}
	public void setCurrentLocation(String currentLocation) {
		this.currentLocation = currentLocation;
	}
	
	@Override
	public String toString() {
		return "Parcel [pid=" + pid + ", sender=" + sender + ", receiver=" + receiver + ", weight=" + weight
				+ ", distance=" + distance + ", status=" + status + ", charges=" + charges + ", sourceStation="
				+ sourceStation + ", destinationStation=" + destinationStation + ", currentLocation=" + currentLocation
				+ "]";
	}
	public void updateStatus(String status) {
		this.status=status;
		System.out.println("Parcel status updated successfully");
	}
	public String getTrackingId() {
	    return "RPMS" + pid;
	}
	public abstract double calculateCharges();
	

}
