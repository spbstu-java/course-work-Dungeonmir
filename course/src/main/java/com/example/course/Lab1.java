package com.example.course;

public class Lab1 {
    private final Hero hero;

    public Lab1() {
        this.hero = new Hero("Герой", new WalkingStrategy());
    }

    public String move(int choice, String from, String to) {
        switch (choice) {
            case 1 -> hero.setMovementStrategy(new WalkingStrategy());
            case 2 -> hero.setMovementStrategy(new HorseRidingStrategy());
            case 3 -> hero.setMovementStrategy(new FlyingStrategy());
            case 4 -> hero.setMovementStrategy(new CrawlingStrategy());
            case 5 -> hero.setMovementStrategy(new SwimmingStrategy());
            default -> {
                return "Неверный выбор. Введите число от 1 до 5.";
            }
        }
        return hero.move(from, to);
    }
}