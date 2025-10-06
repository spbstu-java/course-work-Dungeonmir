package com.example.course;

public class FlyingStrategy implements MovementStrategy {
    @Override
    public String move(String from, String to) {
        return ("Герой летит из " + from + " в " + to);
    }
}