package com.example.course;

public class HorseRidingStrategy implements MovementStrategy {
    @Override
    public String move(String from, String to) {
        return ("Герой едет на лошади из " + from + " в " + to);
    }
}