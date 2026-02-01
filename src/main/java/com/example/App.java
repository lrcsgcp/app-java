package com.example;

public class App {
    public static void main(String[] args) {
        System.out.println("Hola desde Jenkins + Docker!");
        while(true) {
            try {
                Thread.sleep(5000);
            } catch(Exception e){}
        }
    }
}
