package com.example.northshoreproject2;

public class Room {
    private int roomNumber;
    private int capacity;

    public Room(int roomNumber, int capacity) {
        this.roomNumber = roomNumber;
        this.capacity = capacity;
    }

    public String getRoomDetails() {
        return "Room #" + roomNumber + ", Cap:" + capacity + ". ";
    }
}
