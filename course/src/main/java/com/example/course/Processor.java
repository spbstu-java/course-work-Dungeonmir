package com.example.course;

import java.util.Arrays;
import java.util.function.Consumer;

public class Processor {
    private final String id;
    private final Consumer<String> log;

    public Processor(String id, Consumer<String> log) {
        this.id = id;
        this.log = log;
    }

    public void start() {
        log.accept("Processor " + id + " starts");
    }

    public void stop() {
        log.accept("Processor " + id + " stops");
    }

    @Repeat(times = 2)
    protected void process(int[] data) {
        log.accept("Processor " + id + " processes data " + Arrays.toString(data));
    }

    @Repeat(times = 3)
    protected void validate(int[] data) {
        log.accept("Processor " + id + " validates data " + Arrays.toString(data));
    }

    private void reset(String var) {
        log.accept("Processor " + id + " resets " + var + " to 0");
    }

    @Repeat(times = 4)
    private void log(String status) {
        this.log.accept("Processor " + id + ": " + status);
    }
}
