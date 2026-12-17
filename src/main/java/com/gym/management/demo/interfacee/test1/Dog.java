package com.gym.management.demo.interfacee.test1;

public class Dog implements Animal{
    @Override
    public void voice() {
        System.out.println("dog bark");
    }

    @Override
    public void eat() {

        System.out.println("dog are non-vegitarian");
    }
}
