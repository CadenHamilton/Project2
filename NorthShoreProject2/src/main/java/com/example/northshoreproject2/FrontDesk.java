package com.example.northshoreproject2;

import java.util.ArrayList;
import java.util.HashMap;

public class FrontDesk {
    public static class UserList {
        private static HashMap<String, Guest> users = new HashMap<>();

        public static void registerGuest(String username, String password, String fullName) {
            if(users.containsKey(username)) {
                System.out.println("Username already taken!");
            } else {
                Guest newGuest = new Guest(username, password, fullName);
                users.put(username, newGuest);
            }
        }
    }


}
