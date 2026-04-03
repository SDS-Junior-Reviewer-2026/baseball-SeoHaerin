package org.example;

public class Game {
    public void guess(String guessNumber) {
        if(guessNumber==null) {
            throw new IllegalArgumentException("Wrong !! -_-");
        }

        if (guessNumber.length() != 3) {
            throw new IllegalArgumentException();
        }
    }
}

