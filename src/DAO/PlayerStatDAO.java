package DAO;

import Model.Player;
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

    public List<PlayerStat> getPlayerList(Round selectedRound) {
        List<PlayerStat> playerList = new ArrayList<>();

        int roundNumber = selectedRound.getRoundNumber();

        String sql = """
            select p.id, p.name, p.yearOfBirth, p.nationality, p.eloCofficient, 
                   sum(earnedScore) as totalScore, 
                   sum(1 - earnedScore) as totalScoreOfOpponent, 
                   p.eloCofficient + sum(eloChange) as instantEloCoefficient
            from tblPlayer as p
            join tblMatchPlayer as mp on p.id = mp.tblPlayerID
            join tblMatch as m on m.id = mp.tblMatchID
            join tblRound as r on r.id = m.tblRoundID
            where r.roundNumber <= ? and r.tblSeasonID = 1
            group by p.id
            order by 
                totalScore desc,
                totalScoreOfOpponent desc,
                instantEloCoefficient desc
        """;

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, roundNumber);
            ResultSet rs = ps.executeQuery();

            while(rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                String nationality = rs.getString("nationality");
                int yearOfBirth = rs.getInt("yearOfBirth");
                float eloCoefficient = rs.getFloat("eloCofficient");
                float totalScore = rs.getFloat("totalScore");
                float totalOpponentScore = rs.getFloat("totalScoreOfOpponent");
                float instantEloCoefficient = rs.getFloat("instantEloCoefficient");
                PlayerStat playerStat = new PlayerStat(id, name, nationality, yearOfBirth, eloCoefficient, totalScore, totalOpponentScore,instantEloCoefficient);
                playerList.add(playerStat);
            }
        } catch(Exception e) {
            e.printStackTrace();
        }

        return playerList;
    }

    public List<PlayerStat> getMetOpponents(PlayerStat player, Round selectedRound) {
        List<PlayerStat> opponents = new ArrayList<>();
        int playerID = player.getId();
        int roundNumber = selectedRound.getRoundNumber();

        String sql = """
                select p.id, p.name
                from tblMatchPlayer as mp1
                join tblMatchPlayer as mp2
                	on mp1.tblMatchID = mp2.tblMatchID
                    and mp1.tblPlayerID != mp2.tblPlayerID
                join tblMatch as m
                	on mp1.tblMatchID = m.ID
                join tblRound as r
                	on m.tblRoundID = r.ID
                join tblPlayer as p
                	on p.id = mp2.tblPlayerID
                where mp1.tblPlayerID = ? and r.roundNumber <= ? and r.tblSeasonID = 1
        """;

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, playerID);
            ps.setInt(2, roundNumber);

            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                PlayerStat playerStat = new PlayerStat(id, name);
                opponents.add(playerStat);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return opponents;
    }
}
