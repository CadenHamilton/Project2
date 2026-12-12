package com.example.northshoreproject2;

import java.util.ArrayList;
import java.util.HashMap;

public class FrontDesk {
    public static class UserList {
        //username, guest
        private static HashMap<String, Guest> users = new HashMap<>();

        public static void registerGuest(String username, String password, String fullName) {
            if(users.containsKey(username)) {
                System.out.println("Username already taken!");
            } else {
                Guest newGuest = new Guest(username, password, fullName);
                users.put(username, newGuest);
                System.out.println("New user registered.");
            }
        }
        public static void bookRoom(int roomNum, String username, String password) {
            if(RoomList.rooms.containsKey(roomNum) && users.containsKey(username)) {
                if(RoomList.rooms.get(roomNum).isBooked()) {
                    System.out.println("Already booked.");
                }
                if(users.get(username).login(password)) {
                    RoomList.rooms.get(roomNum).book(username);
                } else {
                    System.out.println("Incorrect username or password.");
                }
            }
        }
    }

    public static class RoomList {
        private static HashMap<Integer, Room> rooms = new HashMap<>();
        private static int[] floors = {0, 0, 0};

        public static void addRoom(int floor, int capacity) {
            if(1 <= floor && floor <= 3 && floors[floor - 1] < 100) {
                int roomNumber = (floor * 100) + floors[floor - 1];
                floors[floor - 1] += 1;
                Room newRoom = new Room(roomNumber, capacity);
                rooms.put(roomNumber, newRoom);
            } else {
                System.out.println("Invalid room location.");
            }
        }

        public static String roomsToString() {
            StringBuilder sb = new StringBuilder();
            for(Integer i : rooms.keySet()) {
                Room r = rooms.get(i);
                sb.append(r.getRoomDetails());
            }
            return sb.toString();
        }
    }


}
