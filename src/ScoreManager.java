public class ScoreManager {
    private static int highScore = 0;

    public static void updateHighScore(int score) {
        if (score > highScore) {
            highScore = score;
        }
    }

    public static int getHighScore() {
        return highScore;
    }
}
