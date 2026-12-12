package com.example.northshoreproject2;

public class Guest {
    private String username;
    private String password;
    private String fullName;
    private Bill bill = new Bill();

    public Guest(String u, String p, String f) {
        username = u;
        password = p;
        fullName = f;
    }

    public boolean login(String pass) {
        return (pass.equals(password));
    }
}
