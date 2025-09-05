import java.util.Map;
import java.util.Scanner;

public class TennisGame {
    private int player1Score = 0;
    private int player2Score = 0;
    // Represents the current status of the game (playing, deuce, advantage, win, etc.)
    private EnumGameStatus gameStatus = EnumGameStatus.PLAYING;
    // Maps numeric scores to tennis terms
    private final Map<Integer, String> scoresMap = Map.of(
            0, "Love",
            1, "15",
            2, "30",
            3, "40"
    );

    // Resets the game to its initial state
    private void resetGame() {
        player1Score = 0;
        player2Score = 0;
        gameStatus = EnumGameStatus.PLAYING;
    }

    // Converts a numeric score into tennis terms
    public String getTennisScore(int score) {
        return scoresMap.getOrDefault(score, "40"); // if the score is higher than 3, it defaults to "40"
    }

    // Updates the game status based on the players' scores
    public void updateGameStatus() {
        if (player1Score >= 3 && player2Score >= 3) { // If both players have 3 or more points, check for DEUCE, ADVANTAGE, or WIN
            switch (player1Score - player2Score) {
                case 0 -> gameStatus = EnumGameStatus.DEUCE;
                case 1 -> gameStatus = EnumGameStatus.ADVANTAGE_PLAYER1;
                case 2 -> gameStatus = EnumGameStatus.WIN_PLAYER1;
                case -1 -> gameStatus = EnumGameStatus.ADVANTAGE_PLAYER2;
                case -2 -> gameStatus = EnumGameStatus.WIN_PLAYER2;
            }
        } else {
            if (player1Score >= 4) { // If a player reaches 4 points while the opponent has fewer than 3, declare them the winner

                gameStatus = EnumGameStatus.WIN_PLAYER1;
            } else if (player2Score >= 4) {
                gameStatus = EnumGameStatus.WIN_PLAYER2;
            }
        }
    }

    // Displays the current result of the game
    public void showGameResult() {
        if(gameStatus == EnumGameStatus.PLAYING) { // If still playing, show the score for each player
            System.out.println("Score: (" + getTennisScore(player1Score) + "-" + getTennisScore(player2Score) + ")");
        }
        else { // Show the special game status or winner
            System.out.println(gameStatus.showGameResult());
        }
    }

    // Checks if the game is over
    private boolean isGameOver() {
        return gameStatus.equals(EnumGameStatus.WIN_PLAYER1) || gameStatus.equals(EnumGameStatus.WIN_PLAYER2);
    }

    // Main game loop
    public void playGame(Scanner scanner) {
        resetGame();
        String pointWinner;

        System.out.println("=====================================");
        System.out.println("🎾  Welcome to the Tennis Game!  🎾");
        System.out.println("=====================================");
        System.out.println("Let's start...\n");


        while (!isGameOver()) { // keep asking for the point winner until the game ends
            System.out.print("Enter the point winner (1 for [Player 1], 2 for [Player 2]): ");
            pointWinner = scanner.next();

            if (!pointWinner.equals("1") && !pointWinner.equals("2")) { // If the user input is invalid, ask again
                System.out.println("Enter a valid point winner (1 for [Player 1], 2 for [Player 2])");
                continue; // jump to the next iteration
            }

            if (pointWinner.equals("1")) { // Increment the player's score accordingly
                player1Score++;
            } else {
                player2Score++;
            }

            // update the game status and display the current result to the user
            updateGameStatus();
            showGameResult();
        }
    }

    // only for testing purposes
    public EnumGameStatus getGameStatus() {
        return gameStatus;
    }
}