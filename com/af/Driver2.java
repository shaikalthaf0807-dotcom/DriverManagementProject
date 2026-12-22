package com.af;

public class Driver2 {
	
	private int driverId;
	
	private String driverName;
	
	private String category;
	
	private double distanceTravelled;
	
	Driver2(){
		
	}
	
	Driver2(int id,String name,String category,double distance){
		this.driverId=id;
		this.driverName=name;
		this.category=category;
		this.distanceTravelled=distance;
	}
	
	public void setDriverId(int id) {
		this.driverId=id;
	}
	public int getDriverId() {
		return driverId;
	}
	
	public void setDriverName(String name) {
		this.driverName=name;
	}
	public String getDriverName() {
		return driverName;
	}
	
	public void setCategory(String category) {
		this.category=category;
	}
	public String getCategory() {
		return category;
	}
	
	public void setDistanceTravelled(double distance) {
		this.distanceTravelled=distance;
	}
	public double getDistanceTravelled() {
		return distanceTravelled;
	}

	@Override
	public String toString() {
		return "Driver2 [driverId=" + driverId + ", driverName=" + driverName + ", category=" + category
				+ ", distanceTravelled=" + distanceTravelled + "]";
	}
	
	

}
