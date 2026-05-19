package Model;

public class MatchPlayer {
    private int id;
    private Player player;
    private String colorOfChess;
    private float earnedScore;
    private float opponentEarnedScore;
    private float eloChange;

    public MatchPlayer(Player player, String colorOfChess) {
        this.player = player;
        this.colorOfChess = colorOfChess;
    }

    public Player getPlayer() {
        return player;
    }

    public String getColorOfChess() {
        return colorOfChess;
    }
}
