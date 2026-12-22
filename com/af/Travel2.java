package com.af;

import java.util.ArrayList;

public class Travel2 {
	
	public boolean isCarDriver(Driver2 name) {
		if("Car".equals(name.getCategory())) {
			return true;
		}else {
			return false;
		}
	}
	
	
	public String retrivebyDriverId(ArrayList<Driver2> driver,int id) {
		for(Driver2 dId:driver) {
			if(dId.getDriverId()==id) {
				return "Driver name is " +dId.getDriverName()+" Belonging to the category "+dId.getCategory()+" traveled "+dId.getDistanceTravelled()+" KM so far";
			}
		}
		return "Id not Found";
	}
	
	
	public int retriveCountOfDrivers(ArrayList<Driver2> driver, String cat) {
		int count=0;
		for(Driver2 d:driver) {
			if(d.getCategory().equals(cat)) {
				count++;
			}
		}
		return count;
	}
	
	public ArrayList<Driver2> retriveDriver(ArrayList<Driver2> driver,String cat){
		ArrayList<Driver2> newDriver=new ArrayList<Driver2>();
		for(Driver2 D:driver) {
			if(D.getCategory().equals(cat)) {
				newDriver.add(D);
			}
		}
		return newDriver;
		
	}
	
	
	public String maxDistanceTravelledDriver(ArrayList<Driver2> driver) {
		double max=Integer.MIN_VALUE;
		String name="";
		for(Driver2 D:driver) {
			if(D.getDistanceTravelled()>max) {
				max=D.getDistanceTravelled();
				name=D.getDriverName();
			}
		}
		return "Maximum Distance Travelled Driver :"+name;
		
	}

}
