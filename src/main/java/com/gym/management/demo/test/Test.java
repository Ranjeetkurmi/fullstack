package com.gym.management.demo.test;

import com.gym.management.demo.interfacee.Bike;
import com.gym.management.demo.interfacee.Car;
import com.gym.management.demo.interfacee.test1.Animal;
import com.gym.management.demo.interfacee.test1.Dog;

import java.util.ArrayList;
import java.util.List;

public class Test {
    public static void main(String[] args) {

        Car car=new Car();
        car.start();
        car.stop();

        Bike bike=new Bike();
        bike.start();
        bike.stop();

        Animal animal=new Dog();
        animal.eat();
        animal.voice();
        List<String>list=new ArrayList<>(List.of("Ranjeet","Sameer","Ankit"));

        int index = list.indexOf("Ranjeet");
        list.set(index,"Kaveeta");
        System.out.println(list);
    }
}
