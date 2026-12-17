package com.gym.management.demo.interfacee;

public class Bike implements Vehicle{
    @Override
    public void start() {
        System.out.println("Bike is getting started");
    }

    @Override
    public void stop() {

        System.out.println("Bike is getting stopped");
    }
}
