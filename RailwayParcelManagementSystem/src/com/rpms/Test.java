
package com.rpms;

import java.util.Scanner;

public class Test {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		ParcelService service=new ParcelService();
		while(true) {
			System.out.println("*************************************");
			System.out.println("*************************************");
			System.out.println("**Railyway Parcel Management System**");
			System.out.println("********1.Create Customer ********");
			System.out.println("********2.Book Parcel***********");
			System.out.println("********3.Track Parcel***********");
			System.out.println("********4.Update Delivery Status***********");
			System.out.println("********5.View All Parcels***********");
			System.out.println("********6.Cancel Parcel***********");
			System.out.println("********7.Exit***********");
			System.out.println("*************************************");
			System.out.println("*************************************");
			int choice=sc.nextInt();
			switch(choice) {
			         case 1:
			        	 System.out.println("Enter customer id");
			        	 int cus_id=sc.nextInt();
			        	 System.out.println("Enter customer name");
			        	 String cus_name=sc.next();
			        	 System.out.println("Enter Phone Number");
			        	 String number=sc.next();
			        	 System.out.println("Enter Address");
			        	 String address=sc.next();
			        	 service.createCustomer(cus_id,cus_name,number,address);
			        	 break;
			         case 2:
			        	 System.out.println("Enter parcel id");
			        	 int pid=sc.nextInt();
			        	 System.out.println("Enter Sender id");
			        	 int sid=sc.nextInt();
			        	 System.out.println("Enter reciever id");
			        	 int rid=sc.nextInt();
			        	 System.out.println("Enter Parcel Type(Normal/Express)");
			        	 String type=sc.next();
			        	 System.out.println("Enter Parcel weight");
			        	 double weight=sc.nextDouble();
			        	 System.out.println("Enter Distance in KM:");
			        	 double dis=sc.nextDouble();
			        	 System.out.println("Enter Source Station");
			        	 String sourStation=sc.next();
			        	 System.out.println("Enter Dest Station");
			        	 String desStation=sc.next();
				try {
					service.bookParcel(pid,sid,rid,type,weight,dis,sourStation,desStation);
				} catch (InvalidParcelException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			        	 break;
			         case 3:
			        	 System.out.println("Enter Parcel Id:");
			        	  pid=sc.nextInt();
			        	  service.trackParcel(pid);
			        	  break; 
			         case 4:
			        	 System.out.println("Enter Parcel ID");
			        	 pid=sc.nextInt();
			        	 sc.nextLine();
			        	 System.out.println("Enter New Status:");
			        	 String status=sc.nextLine();
			        	 System.out.println("Enter Current Location:");
			        	    String location = sc.nextLine();

			        	    if (status.isBlank()||location.isBlank()) {
			        	        System.out.println("Status and location cannot be empty");
			        	    } else {
			        	        service.updateDeliveryStatus(pid, status, location);
			        	    }
			        	 break;
			         case 5:
			        	 service.viewAllParcels();
			        	 break;
			         case 6:
			        	 System.out.println("Enter Parcel ID:");
			        	 pid=sc.nextInt();
			        	 service.cancelParcel(pid);
			        	 break;
			         case 7:
			        	 return;
			         default:
			        	 System.out.println("Please enter correct choice");
			}
			
		}

	}

}
