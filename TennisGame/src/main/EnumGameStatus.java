public enum EnumGameStatus {
    // All possible statuses of a tennis game with their corresponding message for the user
    PLAYING(""),
    DEUCE("🎾 Deuce!"),
    ADVANTAGE_PLAYER1("🎾 Advantage Player 1!"),
    ADVANTAGE_PLAYER2("🎾 Advantage Player 2!"),
    WIN_PLAYER1("\n🏆 Player 1 wins the game! Congratulations! 🏆\n"),
    WIN_PLAYER2("\n🏆 Player 2 wins the game! Congratulations! 🏆\n");

    // Stores the message to display for each game status
    private final String scoreName;

    // Constructor that sets the display message for each game status
    EnumGameStatus(String name) {
        scoreName = name;
    }

    // Returns the message to display to the user
    public String showGameResult() {
        return scoreName;
    }
}
