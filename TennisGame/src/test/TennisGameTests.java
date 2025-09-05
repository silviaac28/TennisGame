import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class TennisGameTests {

    private final TennisGame tennisGame = new TennisGame();
    // Used to capture console output
    private static ByteArrayOutputStream outContent;

    @BeforeAll
    public static void setUp() {
        // Allows verification of what showGameResult and playGame print
        outContent = new ByteArrayOutputStream();
        System.setOut(new PrintStream(outContent));
    }

    // ------- Tests for getTennisScore -------
    @Test
    void testGetTennisScore() {
        assertEquals("Love", tennisGame.getTennisScore(0));
        assertEquals("15", tennisGame.getTennisScore(1));
        assertEquals("30", tennisGame.getTennisScore(2));
        assertEquals("40", tennisGame.getTennisScore(3));
        // checking default value for different score
        assertEquals("40", tennisGame.getTennisScore(10));
    }

    // ------- Tests for updateGameStatus -------
    @Test
    void testUpdateGameStatus_Deuce() {
        setScores(3, 3); // DEUCE scenario
        tennisGame.updateGameStatus();
        assertEquals(EnumGameStatus.DEUCE, tennisGame.getGameStatus());
    }

    @Test
    void testUpdateGameStatus_AdvantagePlayer1() {
        setScores(4, 3); // Advantage Player 1 scenario
        tennisGame.updateGameStatus();
        assertEquals(EnumGameStatus.ADVANTAGE_PLAYER1, tennisGame.getGameStatus());
    }

    @Test
    void testUpdateGameStatus_WinPlayer1() {
        setScores(5, 3); // Player 1 wins scenario
        tennisGame.updateGameStatus();
        assertEquals(EnumGameStatus.WIN_PLAYER1, tennisGame.getGameStatus());
    }

    @Test
    void testUpdateGameStatus_AdvantagePlayer2() {
        setScores(3, 4); // Advantage Player 2 scenario
        tennisGame.updateGameStatus();
        assertEquals(EnumGameStatus.ADVANTAGE_PLAYER2, tennisGame.getGameStatus());
    }

    @Test
    void testUpdateGameStatus_WinPlayer2() {
        setScores(3, 5); // Player 2 wins scenario
        tennisGame.updateGameStatus();
        assertEquals(EnumGameStatus.WIN_PLAYER2, tennisGame.getGameStatus());
    }

    // ------- Tests for showGameResult -------
    @Test
    void testShowGameResult_Playing() {
        setScores(1, 2); // Game is still in progress, should print current score
        tennisGame.updateGameStatus();
        tennisGame.showGameResult();
        assertTrue(outContent.toString().contains("Score: (15-30)"));
    }

    @Test
    void testShowGameResult_Playing_LoveScore() {
        setScores(0, 3); // Game is still in progress, should print (Love-40)
        tennisGame.updateGameStatus();
        tennisGame.showGameResult();
        assertTrue(outContent.toString().contains("Score: (Love-40)"));
    }

    @Test
    void testShowGameResult_WinPlayer1() {
        setScores(4, 0); // should print Player 1 wins
        tennisGame.updateGameStatus();
        tennisGame.showGameResult();
        assertTrue(outContent.toString().contains(EnumGameStatus.WIN_PLAYER1.showGameResult()));
    }

    // ------- Tests for playGame -------
    @Test
    void testPlayGame_Player1Wins() {
        String input = "1\n1\n1\n1\n"; // input where Player 1 wins with 4 straight points
        Scanner scanner = new Scanner(new ByteArrayInputStream(input.getBytes()));
        tennisGame.playGame(scanner);
        assertTrue(outContent.toString().contains(EnumGameStatus.WIN_PLAYER1.showGameResult()));
    }

    @Test
    void testPlayGame_Player2Wins() {
        String input = "2\n2\n2\n2\n"; // input where Player2 wins with 4 straight points
        Scanner scanner = new Scanner(new ByteArrayInputStream(input.getBytes()));
        tennisGame.playGame(scanner);
        assertTrue(outContent.toString().contains(EnumGameStatus.WIN_PLAYER2.showGameResult()));
    }

    @Test
    void testPlayGame_InvalidInput() {
        String input = "3\n1\n1\n1\n1\n"; // first input is invalid, then player 1 wins
        Scanner scanner = new Scanner(new ByteArrayInputStream(input.getBytes()));
        tennisGame.playGame(scanner);
        // should ask the user to enter a valid point winner
        assertTrue(outContent.toString().contains("Enter a valid point winner"));
        assertTrue(outContent.toString().contains(EnumGameStatus.WIN_PLAYER1.showGameResult()));
    }

    // ---------------- helper method ----------------

    private void setScores(int p1, int p2) {
        // Use reflection because player1Score and player2Score are private
        try {
            var field1 = TennisGame.class.getDeclaredField("player1Score");
            var field2 = TennisGame.class.getDeclaredField("player2Score");
            field1.setAccessible(true);
            field2.setAccessible(true);
            field1.setInt(tennisGame, p1);
            field2.setInt(tennisGame, p2);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}