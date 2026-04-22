package Game;

import java.util.Random;
import java.util.Scanner;
import Game.GameGeneric;
import Game.GameWriteable;

public class RockPaperScissors extends GameGeneric implements GameWriteable {
    private int wins = 0;
    private static int consecutiveMatchesWon = 0;
    private boolean matchWon = false;

    @Override
    public void play(Scanner sc) {
        Random rand = new Random();
        String[] options = {"rock", "paper", "scissors"};
        wins = 0;
        matchWon = false;

        System.out.println("Best of 3 Rock Paper Scissors!");
        for (int round = 1; round <= 3; round++) {
            System.out.println("Round " + round + ": choose rock, paper, or scissors.");
            String playerChoice = sc.next().trim().toLowerCase();
            while (!playerChoice.equals("rock") && !playerChoice.equals("paper") && !playerChoice.equals("scissors")) {
                System.out.println("Invalid choice. Type rock, paper, or scissors.");
                playerChoice = sc.next().trim().toLowerCase();
            }

            String computerChoice = options[rand.nextInt(options.length)];
            System.out.println("Computer chose " + computerChoice + ".");

            if (playerChoice.equals(computerChoice)) {
                System.out.println("Tie this round.");
            } else if (
                    (playerChoice.equals("rock") && computerChoice.equals("scissors")) ||
                    (playerChoice.equals("paper") && computerChoice.equals("rock")) ||
                    (playerChoice.equals("scissors") && computerChoice.equals("paper"))) {
                System.out.println("You win this round!");
                wins++;
            } else {
                System.out.println("Computer wins this round.");
            }
        }

        System.out.println("Match over. You won " + wins + " out of 3 rounds.");
        if (wins >= 2) {
            matchWon = true;
            consecutiveMatchesWon++;
            System.out.println("You won the match! Current win streak: " + consecutiveMatchesWon);
        } else {
            matchWon = false;
            consecutiveMatchesWon = 0;
            System.out.println("You lost the match. Win streak reset.");
        }
    }

    @Override
    public String getScore() {
        return String.valueOf(consecutiveMatchesWon);
    }

    @Override
    public boolean isHighScore(String score, String currentHighScore) {
        if (currentHighScore == null) return true;
        int newScore = Integer.parseInt(score);
        int highScore = Integer.parseInt(currentHighScore);
        return newScore > highScore;
    }
}