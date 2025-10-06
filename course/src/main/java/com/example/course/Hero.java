package com.example.course;

public class Hero {
    private MovementStrategy movementStrategy;
    private final String name;

    public Hero(String name, MovementStrategy movementStrategy) {
        this.name = name;
        this.movementStrategy = movementStrategy;
    }

    public void setMovementStrategy(MovementStrategy movementStrategy) {
        this.movementStrategy = movementStrategy;
    }

    public String move(String from, String to) {
        return movementStrategy.move(from, to);
    }
}