package com.example.northshoreproject2;

public class Room {
    private boolean booked;
    private String user;
    private int roomNumber;
    private int capacity;

    public Room(int roomNumber, int capacity) {
        this.roomNumber = roomNumber;
        this.capacity = capacity;
        booked = false;
        user = "None";
    }

    public boolean isBooked() {
        return booked;
    }

    public String getRoomDetails() {
        return "Room #" + roomNumber + ", Cap:" + capacity + ", booked by: " + user + ". ";
    }

    public void book(String user) {
        if(!booked) {
            this.user = user;
            booked = true;
            System.out.println(roomNumber + " was booked by " + user + ". ");
        } else {
            System.out.println(roomNumber + " is already booked.");
        }
    }
}
