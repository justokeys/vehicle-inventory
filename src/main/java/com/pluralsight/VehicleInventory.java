package com.pluralsight;

import java.util.Arrays;
import java.util.Objects;
import java.util.Scanner;

public class VehicleInventory {
   public static Scanner thescanner = new Scanner(System.in);
    public static void main(String[] args) {
        Vehicle[] vehicleList = new Vehicle[20];
        vehicleList[0] = new Vehicle(101121, "ford explorer", "red", 45000, 13500);
        vehicleList[1] = new Vehicle(101122, "toyota camry", "blue", 60000, 11000);
        vehicleList[2] = new Vehicle(101123, "chevrolet malibu", "black", 50000, 9700);
        vehicleList[3] = new Vehicle(101124, "honda civic", "white", 70000, 7500);
        vehicleList[4] = new Vehicle(101125, "subaru outback", "green", 55000, 14500);
        vehicleList[5] = new Vehicle(101126, "jeep wrangler", "yellow", 30000, 16000);

        int counter = vCounter(vehicleList);

        boolean isRunning = true;
        while (isRunning ) {



            System.out.println("What do you want to do?");
            System.out.println(" 1 - List all vehicles");
            System.out.println(" 2 - Search by make/model");
            System.out.println(" 3 - Search by price range");
            System.out.println(" 4 - Search by color");
            System.out.println(" 5 - Add a vehicle");
            System.out.println(" 6 - Quit");
            System.out.println("Enter your command: ");
            int command = thescanner.nextInt();
            switch (command) {
                case 1:
                    listAllVehicles(vehicleList);
                    break;
                case 2:
                    findVehiclesByPrice(vehicleList);
                    break;
                case 5:
                    addAVehicle(vehicleList);
                    break;
                case 6:
                    isRunning = false;
            }

        }

    }

  public static int vCounter(Vehicle[] vehicleList) {
        int count = 0;
      for (int i = 0; i < vehicleList.length; i++) {
          if (vehicleList[i] == null){
           continue;

          }
          count++;

      }
      System.out.println("Current inventory: " + count);

      return count;


  }


public static void listAllVehicles ( Vehicle[] vehicleList){

        for (int i = 0; i < vehicleList.length; i++) {

            if(vehicleList[i] != null)
            System.out.println(vehicleList[i].getMakeModel());

        }

}

public static void findVehiclesByColor(Vehicle[] vehicleList){
        String carColor = thescanner.nextLine();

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

    public static void findVehiclesByPrice(Vehicle[] vehicleList){

        Arrays.sort(vehicleList);

        System.out.println("what price range are you looking for ?");

        String priceRange = thescanner.nextInt();

        for (int i = 0; i < vehicleList.length; i++) {

            if (priceRange.equalsIgnoreCase("low")) {
                System.out.println(vehicleList[i].getPrice() <= 13000);
            }


                    }



                   // System.out.println(vehicleList[i].getPrice() + " : " + vehicleList[i].getMakeModel());
                }

        }
    }


  public static void addAVehicle (Vehicle[] vehicleList){
        for (int i = 0; i < vehicleList.length; i++) {

            if (vehicleList[i] == null) {
                System.out.println("What is your vehicle id?");
                int vehicleId1 = thescanner.nextInt();
                thescanner.nextLine();
                System.out.println("What is make and model?");

                String makeModel = thescanner.nextLine();

                System.out.println("What is color?");

                String color1 = thescanner.nextLine();

                System.out.println("What is your odometerReading ?");

                int odoV = thescanner.nextInt();

                System.out.println("what is the price ?");

                double price1 = thescanner.nextDouble();

                vehicleList[i] = new Vehicle(vehicleId1, makeModel, color1, odoV, price1);

                break;
            }

        }



    }









}
