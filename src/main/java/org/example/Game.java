package org.example;

public class Game {
    public void guess(Object o) {
        if(o==null) {
            throw new IllegalArgumentException("Wrong !! -_-");
        }
    }
}

