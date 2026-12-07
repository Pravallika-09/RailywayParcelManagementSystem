package com.rpms;

import java.util.LinkedHashMap;

public class ParcelService {
	LinkedHashMap<Integer, Customer> customers=new LinkedHashMap<>();
	LinkedHashMap<Integer, Parcel> parcels = new LinkedHashMap<>();
	

	public void createCustomer(int cus_id, String cus_name, String number, String address) {
		if(customers.containsKey(cus_id)) {
			System.out.println("Customer id already exist");
		}else if(isPhoneNumberExits(number)){
			System.out.println("Phone number is exist");
		}else {
			Customer cus=new Customer(cus_id,cus_name,number,address);
			customers.put(cus_id, cus);
			System.out.println("Customer created successfully");
		}
		
	}
	public  boolean isPhoneNumberExits(String number) {
		for(Customer c:customers.values()) {
			if(c.getNumber().equals(number)) {
				return true;
			}
		}
		return false;
	}
	
	
	public void bookParcel(int pid, int sid, int rid, String type, double weight, double dis,String sourceStation,String
			destinationStation) throws InvalidParcelException{
		if (weight <= 0) {
		    throw new InvalidParcelException("Parcel weight must be greater than zero");
		}

		if (dis <= 0) {
		    throw new InvalidParcelException("Distance must be greater than zero");
		}
	   if(customers.containsKey(sid)&& customers.containsKey(rid)) {
		
		  if(parcels.containsKey(pid)) {
	    	  System.out.println("Parcel id already exist");
	      }else {
	    	  Customer sender=customers.get(sid);
	    	  Customer receiver=customers.get(rid);
	    	  if(type.equalsIgnoreCase("Normal")) {
	    		  Parcel parcel = new NormalParcel(pid, sender, receiver,
	    	                    weight, dis, "Booked", 0, sourceStation,
	    			            destinationStation, sourceStation);
	    		  double charges=parcel.calculateCharges();
	    		  parcel.setCharges(charges);
	    		  parcels.put(pid, parcel);
	    		  System.out.println("Normal parcel booked successfully");
	    		  System.out.println("Total charges: "+charges);
	    	  }else if (type.equalsIgnoreCase("Express")) {
	    		  Parcel parcel = new ExpressParcel(pid, sender, receiver,
	    			        weight, dis, "Booked", 0, sourceStation,
	    			        destinationStation, sourceStation);
	    		    double charges=parcel.calculateCharges();
		    		parcel.setCharges(charges);
	    		    parcels.put(pid, parcel);

	    		    System.out.println("Express parcel booked successfully");
	    		    System.out.println("Total Charges: "+charges);
	    		}
	    		else {
	    		    System.out.println("Invalid parcel type");
	    		}
	      }
		
	}else {
		System.out.println("Sender or Receiver id does not exist");
	}
}
	public void trackParcel(int pid) {
		if(parcels.containsKey(pid)) {
			Parcel parcel=parcels.get(pid);
			  System.out.println("Tracking ID: " + parcel.getTrackingId());
		        System.out.println("Parcel ID: " + parcel.getPid());
		        System.out.println("Sender: " + parcel.getSender().getName());
		        System.out.println("Receiver: " + parcel.getReceiver().getName());
		        System.out.println("Source Station: " + parcel.getSourceStation());
		        System.out.println("Destination Station: " + parcel.getDestinationStation());
		        System.out.println("Current Location: " + parcel.getCurrentLocation());
		        System.out.println("Status: " + parcel.getStatus());
		}else {
			System.out.println("Parcel ID not found");
		}
		
	}

public void updateDeliveryStatus(int pid, String status, String location) {
    if (parcels.containsKey(pid)) {
        if (status == null || status.isBlank() ||
            location == null || location.isBlank()) {
            System.out.println("Status and location cannot be empty");
            return;
        }
        Parcel parcel = parcels.get(pid);
        parcel.updateStatus(status);
        parcel.setCurrentLocation(location);
        System.out.println(parcel);
    } else {
        System.out.println("Parcel ID not found");
    }
}

	public void viewAllParcels() {
		if(parcels.isEmpty()) {
			System.out.println("No parcels available");
		}else {
			for(Parcel p:parcels.values()) {
				System.out.println(p);
			}
		}
		
	}
	public void cancelParcel(int pid) {
		if(parcels.containsKey(pid)) {
			Parcel parcel=parcels.get(pid);
			if(parcel.getStatus().equalsIgnoreCase("Delivered")) {
				System.out.println("Delived parcel cannot be cancelled");
			}else {
				parcels.remove(pid);
				System.out.println("Parcel cancelled successfully");
			}
		}
	}
	
}
