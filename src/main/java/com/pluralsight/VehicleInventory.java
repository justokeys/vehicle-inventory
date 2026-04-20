package com.pluralsight;

import java.util.Objects;
import java.util.Scanner;

public class VehicleInventory {
    public static void main(String[] args) {
        Scanner thescanner = new Scanner(System.in);
        Vehicle[] vehicleList = new Vehicle[20];
        vehicleList[0] = new Vehicle(101121, "ford explorer", "red", 45000, 13500);
        vehicleList[1] = new Vehicle(101122, "toyota camry", "blue", 60000, 11000);
        vehicleList[2] = new Vehicle(101123, "chevrolet malibu", "black", 50000, 9700);
        vehicleList[3] = new Vehicle(101124, "honda civic", "white", 70000, 7500);
        vehicleList[4] = new Vehicle(101125, "subaru outback", "green", 55000, 14500);
        vehicleList[5] = new Vehicle(101126, "jeep wrangler", "yellow", 30000, 16000);





        Vehicle ford = vehicleList[0];

        System.out.println(ford.getPrice());

        listAllVehicles(vehicleList);
        String carColor = "color";

        findVehiclesByPrice(vehicleList ,"red");

    }
public static void listAllVehicles ( Vehicle[] vehicleList){



        for (int i = 0; i < vehicleList.length; i++) {

            if(vehicleList[i] != null)
            System.out.println(vehicleList[i].getMakeModel());

        }









}

public static void findVehiclesByPrice(Vehicle[] vehicleList ,String carColor){

    for (int i = 0; i < vehicleList.length; i++) {

        if(vehicleList[i] != null)
        if(vehicleList[i].getColor().equals(carColor)){
            System.out.println(vehicleList[i].getColor() + " S: " + vehicleList[i].getMakeModel());
    }




    }





}



}
