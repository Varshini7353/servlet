package com.xworkz.singleton.example;

public class SingletonExample {

    private static SingletonExample singletonExample;

    private SingletonExample() {
        System.out.println("Singleton object created");
    }

    public static SingletonExample getInstance() {
        if (singletonExample == null) {
            singletonExample = new SingletonExample();
        }
        return singletonExample;
    }

    public void display() {
        System.out.println("Singleton method called");
    }
}