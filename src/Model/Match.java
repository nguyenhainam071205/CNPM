package Model;

import java.util.List;

public class Match {
    private int id;
    private String tableName;
    private List<MatchPlayer> matchPlayerList;

    public Match(String tableName, List<MatchPlayer> matchPlayerList) {
        this.tableName = tableName;
        this.matchPlayerList = matchPlayerList;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTableName() {
        return tableName;
    }

    public void setTableName(String tableName) {
        this.tableName = tableName;
    }

    public List<MatchPlayer> getMatchPlayerList() {
        return matchPlayerList;
    }

    public void setMatchPlayerList(List<MatchPlayer> matchPlayerList) {
        this.matchPlayerList = matchPlayerList;
    }
}
