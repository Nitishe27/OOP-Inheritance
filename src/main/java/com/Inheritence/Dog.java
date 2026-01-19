package com.Inheritence;

public class Dog extends Animal{
    public Dog(){
        this.noise = "Bark";
    }

    public void display(){
        sound();
        System.out.println("Dog's sound is "+ noise);

    }
}
