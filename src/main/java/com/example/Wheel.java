package com.example;

import org.springframework.stereotype.Component;

@Component
public class Wheel {

    private int size = 17;  // Пример значения по умолчанию

    public int getSize() {
        return size;
    }

    public void setSize(int size) {
        this.size = size;
    }
}



