package com.pluralsight;

import java.util.Objects;
import java.util.Scanner;

public class VehicleInventory {
    Scanner thescanner = new Scanner(System.in);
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

        System.out.println(ford.getColor());

        listAllVehicles(vehicleList);
        String carColor = "color";



        findVehiclesByColor(vehicleList ,"white");

        findVehiclesById(vehicleList, 101122);

        findVehiclesByPrice(vehicleList,13500 );

        System.out.println();

    }
public static void listAllVehicles ( Vehicle[] vehicleList){

        for (int i = 0; i < vehicleList.length; i++) {


            if(vehicleList[i] != null)
            System.out.println(vehicleList[i].getMakeModel());

        }




}

public static void findVehiclesByColor(Vehicle[] vehicleList ,String carColor){

    for (int i = 0; i < vehicleList.length; i++) {

        if(vehicleList[i] != null)
        if(vehicleList[i].getColor().equals(carColor)){
            System.out.println(vehicleList[i].getColor() + " : " + vehicleList[i].getMakeModel());
    }

    }
}


    public static void findVehiclesById(Vehicle[] vehicleList ,int vIDNumber){

        for (int i = 0; i < vehicleList.length; i++) {

            if(vehicleList[i] != null)
                if(vehicleList[i].getVehicleId() == vIDNumber){
                    System.out.println(vehicleList[i].getVehicleId() + " : " + vehicleList[i].getMakeModel());
                }

        }
    }

    public static void findVehiclesByPrice(Vehicle[] vehicleList ,int vPrice){

        for (int i = 0; i < vehicleList.length; i++) {

            if(vehicleList[i] != null)
                if(vehicleList[i].getPrice() == vPrice){
                    System.out.println(vehicleList[i].getPrice() + " : " + vehicleList[i].getMakeModel());
                }

        }
    }









}
