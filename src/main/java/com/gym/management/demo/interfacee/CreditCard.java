package com.gym.management.demo.interfacee;

public class CreditCard implements Payment{
    @Override
    public void pay() {

        System.out.println("Payment using Credit Card");
    }
}
