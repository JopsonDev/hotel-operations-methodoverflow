package com.pluralsight;

import java.util.Scanner;

public class Hotel {
    private int bookedSuites;
    private int bookedBasicRooms;
    private String name;
    private int numberOfRooms;

    public Hotel(String name, int numberOfRooms, int bookedBasicRooms, int bookedSuites) {
        this.name = name;
        this.numberOfRooms = numberOfRooms;
        this.bookedBasicRooms = bookedBasicRooms;
        this.bookedSuites = bookedSuites;
    }

    public Hotel(String name, int numberOfRooms) {
        this.name = name;
        this.numberOfRooms = numberOfRooms;
        this.bookedBasicRooms = 0;
        this.bookedSuites = 0;
    }



    public int getAvaibleSuites(){
        return (numberOfRooms / 2) - bookedSuites; //pretending half the rooms are suites since no direction to how many rooms are suites vs not
    }

    public int getAvaibleRooms(){
        return numberOfRooms - bookedSuites - bookedBasicRooms; 
    }

    public boolean bookRoom(Scanner scanner, int numberOfRooms, boolean isSuite) {
        System.out.print("would you like a suite?(Y/N): ");
        if (scanner.nextLine().equalsIgnoreCase("Y")) {
            isSuite = true;
        }
        scanner.nextLine();
        System.out.println("How many rooms?");
        int request = scanner.nextInt();
        scanner.nextLine();

        if (request <= numberOfRooms) {
            if (isSuite) {
                bookedSuites = request;
            } else {
                bookedBasicRooms = request;
            }
            return true;
        } else {
            System.out.println("Not enough rooms available");
            return false;
        }
    }
}



