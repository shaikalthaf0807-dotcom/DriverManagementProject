package com;

public class TestDriver {
	public static void main(String[] args) {
		Driver driver1=new Driver(1,"Khaja","Car",70.5);
		Driver driver2=new Driver(2,"Rafi","Lorry",150);
		Driver driver3=new Driver(3,"Saifi","Car",100);
		Driver driver4=new Driver(4,"Afroz","Auto",60);
		Driver driver5=new Driver(5,"Althaf","Lorry",200);
		
		Driver[] driverArr=new Driver[5];
		driverArr[0]=driver1;
		driverArr[1]=driver2;
		driverArr[2]=driver3;
		driverArr[3]=driver4;
		driverArr[4]=driver5;
		
		Travels travel=new Travels();
		System.out.println(travel.isCarDriver(driver3));
		travel.retriveByDriverId(driverArr, 2);
		System.out.println(travel.retriveCountOfDriver(driverArr, "Car"));
		System.out.println(travel.retriveDriver(driverArr, "Car"));
		System.out.println(travel.retriveMaximumDistanceTravelledDriver(driverArr));
	}

}
