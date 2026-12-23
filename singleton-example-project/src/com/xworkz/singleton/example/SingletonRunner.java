package com.xworkz.singleton.example;

import com.xworkz.singleton.example.SingletonExample;

public class SingletonRunner {

    public static void main(String[] args) {

        SingletonExample firstObject = SingletonExample.getInstance();
        SingletonExample secondObject = SingletonExample.getInstance();

        firstObject.display();

        System.out.println(firstObject == secondObject);
    }
}