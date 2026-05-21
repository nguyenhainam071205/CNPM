package Model;

import java.util.List;

public class Round {
    private int id;
    private int roundNumber;
    private int seasonID;
    private List<Match> matchList;

    public Round(int id, int roundNumber) {
        this.id = id;
        this.roundNumber = roundNumber;
    }

    public Round(int roundNumber, List<Match> matchList, int seasonID) {
        this.roundNumber = roundNumber;
        this.matchList = matchList;
        this.seasonID = seasonID;

    }

    public void setId(int id) {
        this.id = id;
    }

    public int getId() {
        return id;
    }

    public int getRoundNumber() {
        return roundNumber;
    }

    public List<Match> getMatchList() {
        return matchList;
    }
}
