import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TennisGame game = new TennisGame();
        Scanner scanner = new Scanner(System.in);

        // Keep playing until the user decides to stop
        boolean keepPlaying = true;
        while (keepPlaying) {
            // Play a single game of tennis
            game.playGame(scanner);

            // Ask if the user wants to play again
            System.out.print("Do you want to play a new game? (y/n): ");
            String response = scanner.next();
            // If the user types anything other than "y", stop playing
            if (!response.equalsIgnoreCase("y")) {
                keepPlaying = false;
            }
        }
        // Print goodbye message when the player quits
        System.out.println("\nThanks for playing! See you next game! 🎾");
        scanner.close();
    }
}
