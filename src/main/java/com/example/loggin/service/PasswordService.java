package com.example.loggin.service;

import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PasswordService {

    private Map<String, String> passwords = new HashMap<>();
    private List<String> requests = new ArrayList<>();
    private List<String> authenticated = new ArrayList<>();

    public List<String> getRequests() {
        return requests;
    }

    public List<String> getAuthenticated() {
        return authenticated;
    }

    public String requestPassword(String username) {

        requests.add(username);

        String password = UUID.randomUUID().toString().substring(0,8);

        passwords.put(username, password);

        return password;
    }

    public boolean authenticate(String username, String password) {

        String stored = passwords.get(username);

        if(stored != null && stored.equals(password)) {
            authenticated.add(username);
            return true;
        }

        return false;
    }

}