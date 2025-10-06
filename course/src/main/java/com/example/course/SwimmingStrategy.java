package com.example.course;

public class SwimmingStrategy implements MovementStrategy {
    @Override
    public String move(String from, String to) {
       return ("Герой плывет из " + from + " в " + to);
    }
}