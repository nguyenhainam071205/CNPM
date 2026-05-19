package DAO;

import Model.PlayerStat;
import Model.Round;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PlayerStatDAO extends DAO {
    public PlayerStatDAO() {
        super();
    }

    public List<PlayerStat> getPlayerList(Round round) {
        List<PlayerStat> result = new ArrayList<PlayerStat>();
        String sql = "select p.id, p.name, p.nationality, p.notes, p.yearOfBirth, p.eloCofficient, p.isUnpaired, "
                + "sum(earnedScore) as totalScore, "
                + "sum(1 - earnedScore) as totalScoreOfOpponent, "
                + "eloCofficient + sum(elochange) as instantEloCofficient "
                + "from tblMatchPlayer as mp "
                + "join tblPlayer as p on mp.tblPlayerID = p.ID "
                + "join tblMatch as m on mp.tblMatchID = m.id "
                + "join tblRound as r on m.tblRoundID = r.ID "
                + "where r.roundNumber <= ? and r.tblSeasonID = 1 "
                + "group by p.id "
                + "order by totalScore desc, totalScoreOfOpponent desc, instantEloCofficient desc";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, round.getRoundNumber());
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String nationality = rs.getString("nationality");
                String notes = rs.getString("notes");
                int yearOfBirth = rs.getInt("yearOfBirth");
                float eloCoefficient = rs.getFloat("eloCofficient");
                int isUnpaired = rs.getInt("isUnpaired");
                float totalScore = rs.getFloat("totalScore");
                float totalOpponentScore = rs.getFloat("totalScoreOfOpponent");
                float instantEloCoefficient = rs.getFloat("instantEloCofficient");

                PlayerStat playerStat = new PlayerStat(id, name, nationality, notes,
                        yearOfBirth, eloCoefficient, isUnpaired,
                        totalScore, totalOpponentScore, instantEloCoefficient);
                result.add(playerStat);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return result;
    }
}
