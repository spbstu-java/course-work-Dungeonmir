package com.example.course;

public class WalkingStrategy implements MovementStrategy {
    @Override
    public String move(String from, String to) {
        return ("Герой идет пешком из " + from + " в " + to);
    }
}