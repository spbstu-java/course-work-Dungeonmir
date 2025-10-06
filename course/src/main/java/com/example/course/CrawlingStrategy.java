package com.example.course;

public class CrawlingStrategy implements MovementStrategy {
    @Override
    public String move(String from, String to) {
        return ("Герой ползет из " + from + " в " + to);
    }
}