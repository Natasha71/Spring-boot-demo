package com.example;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Car {

    @Autowired
    private Wheel wheel;

    private Engine engine;

    private Accumulator accumulator;

    private Suspension suspension;

    public Car() {
    }

    @Autowired
    public void setEngine(Engine engine) {
        this.engine = engine;
    }

    @Autowired
    public void setAccumulator(Accumulator accumulator) {
        this.accumulator = accumulator;
    }

    @Autowired
    public void setSuspension(Suspension suspension) {
        this.suspension = suspension;
    }

    public void setWheel(Wheel wheel) {
        this.wheel = wheel;
    }

    public Wheel getWheel() {
        return wheel;
    }

    @Override
    public String toString() {
        return "Car{" +
                "wheel=" + wheel +
                ", engine=" + engine +
                ", accumulator=" + accumulator +
                ", suspension=" + suspension +
                '}';
    }
}
