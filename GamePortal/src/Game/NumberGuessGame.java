package Game;

import java.util.Random;
import java.util.Scanner;
import Game.ErrorCheck;
import Game.GameGeneric;
import Game.GameWriteable;

public class NumberGuessGame extends GameGeneric implements GameWriteable {
    private int attempts = 0;  // Track attempts for scoring

    @Override
    public void play(Scanner sc) {
        Random rand = new Random();
        int numberToGuess = rand.nextInt(100) + 1;  // Random number 1-100
        attempts = 0;
        System.out.println("I'm thinking of a number between 1 and 100. Guess it!");

        while (true) {
            System.out.print("Enter your guess: ");
            int guess = ErrorCheck.getInt(sc);
            attempts++;
            if (guess < numberToGuess) {
                System.out.println("Too low!");
            } else if (guess > numberToGuess) {
                System.out.println("Too high!");
            } else {
                System.out.println("Correct! It took you " + attempts + " attempts.");
                break;
            }
        }
    }

    @Override
    public String getScore() {
        return String.valueOf(attempts);  // Lower attempts = better score
    }

    @Override
    public boolean isHighScore(String score, String currentHighScore) {
        if (currentHighScore == null) return true;  // First score is always high
        int newScore = Integer.parseInt(score);
        int highScore = Integer.parseInt(currentHighScore);
        return newScore < highScore;  // Lower attempts beat higher ones
    }
}