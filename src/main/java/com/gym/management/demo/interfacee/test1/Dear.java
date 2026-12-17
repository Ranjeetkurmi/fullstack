package com.gym.management.demo.interfacee.test1;

public class Dear implements Animal{
    @Override
    public void voice() {
        System.out.println("Dear i don't know");
    }

    @Override
    public void eat() {

        System.out.println("Dear are vegitarian");
    }
}
