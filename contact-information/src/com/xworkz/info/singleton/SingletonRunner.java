package com.xworkz.info.singleton;

public class SingletonRunner {

    public static void main(String[] args) {

        SingletonExample firstObject = SingletonExample.getInstance();
        SingletonExample secondObject = SingletonExample.getInstance();

        firstObject.display();

        System.out.println(firstObject == secondObject);
    }
}