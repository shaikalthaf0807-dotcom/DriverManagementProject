package com.af;

import java.util.ArrayList;

public class Test2 {
	public static void main(String[] args) {
		Driver2 driver1= new Driver2(1,"Althaf","Car",150);
		Driver2 driver2= new Driver2(2,"Afroz","Lorry",100);
		Driver2 driver3= new Driver2(3,"Khaja","Car",50);
		Driver2 driver4= new Driver2(4,"Saifi","Auto",200);
		Driver2 driver5= new Driver2(5,"Wasey","Auto",250);

		ArrayList<Driver2> listDriver= new ArrayList<Driver2>();
		listDriver.add(driver1);
		listDriver.add(driver2);
		listDriver.add(driver3);
		listDriver.add(driver4);
		listDriver.add(driver5);
		
		Travel2 travel=new Travel2();
		System.out.println(travel.isCarDriver(driver2));
		System.out.println(travel.retrivebyDriverId(listDriver, 4));
		System.out.println(travel.retriveCountOfDrivers(listDriver, "Car"));
		System.out.println(travel.retriveDriver(listDriver, "Car"));
		System.out.println(travel.maxDistanceTravelledDriver(listDriver));
		
		
		
	}

}
