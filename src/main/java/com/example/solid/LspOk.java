package com.example.solid;

interface Bird {}
interface Flyable extends Bird { void fly(); }

class Eagle implements Flyable {
    @Override public void fly() { System.out.println("Eagle flying"); }
}

class Penguin implements Bird {}
