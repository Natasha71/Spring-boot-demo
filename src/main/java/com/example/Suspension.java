package com.example;

public class Suspension {
    private Hinge hinge;
    private Differential differential;

    public Suspension(Hinge hinge, Differential differential) {
        this.hinge = hinge;
        this.differential = differential;
    }

    public Hinge getHinge() {
        return hinge;
    }

    public Differential getDifferential() {
        return differential;
    }

    @Override
    public String toString() {
        return "Suspension{" +
                "hinge=" + hinge +
                ", differential=" + differential +
                '}';
    }
}
