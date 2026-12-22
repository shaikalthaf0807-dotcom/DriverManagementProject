package com;

public class Travels  {
	
	
	public boolean isCarDriver(Driver D) {
		if(D.getCategory().equalsIgnoreCase("Car")) {
			return true;
		}else {
			return false;
		}
	}
	
	public void retriveByDriverId( Driver[] driverArr ,int driverId) {
		for(Driver id:driverArr) {
			if(id.getDriverId()==driverId) {
				System.out.println("Driver name is "+ id.getDriverName()+" Belonging to the category "+ id.getCategory()+" traveled "+ id.getTotalDistance()+"KM so far");
			}
	}
	}
	
	public int retriveCountOfDriver(  Driver[] arr, String category) {
		int driverCount=0;
		for(Driver driverCategory:arr) {
			if(category.equalsIgnoreCase(driverCategory.getCategory())) {
				driverCount++;
			}
		}
		return driverCount;
	}
	
	 public Driver[] retriveDriver( Driver[] d , String category) {
		 Driver[] newDriver=new Driver[10];
		 int j=0;
		 for(Driver cat:d) {
			 if(category.equalsIgnoreCase(cat.getCategory())) {
				 newDriver[j]=cat;
				 j++;
			 }
		 }
		 return newDriver;
	 }
	 public String retriveMaximumDistanceTravelledDriver( Driver[] d) {
		 double maxDistance=0;
		 for(Driver D:d) {
			 if(D.getTotalDistance()>maxDistance) {
				 maxDistance=D.getTotalDistance();
			 }
		 }
		 for(Driver name:d) {
			 if(name.getTotalDistance()==maxDistance) {
				 return name.getDriverName();
			 }
		 }
		 return "Driver not Found";
		 
	 }
	 @Override
	public String toString() {
		return super.toString();
	}
	 
	

}
