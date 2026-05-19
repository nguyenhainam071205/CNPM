package DAO;

import Model.Match;
import Model.MatchPlayer;

import java.sql.PreparedStatement;
import java.util.List;

public class MatchPlayerDAO extends DAO {
    public MatchPlayerDAO() {
        super();
    }

    public void addNewMatchPlayerList(Match match) {
        String sql = "INSERT INTO tblMatchPlayer (tblPlayerID, colorOfChess, earnedScore, eloChange, tblMatchID) VALUES (?, ?, ?, ?, ?)";

        List<MatchPlayer> matchPlayerList = match.getMatchPlayerList();
        try {
            for(MatchPlayer matchPlayer : matchPlayerList) {
                PreparedStatement ps = connection.prepareStatement(sql);
                ps.setInt(1, matchPlayer.getPlayer().getId());
                ps.setString(2, matchPlayer.getColorOfChess());
                ps.setNull(3, java.sql.Types.FLOAT);     
                ps.setNull(4, java.sql.Types.FLOAT);
                ps.setInt(5, match.getId());
                ps.executeUpdate();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}