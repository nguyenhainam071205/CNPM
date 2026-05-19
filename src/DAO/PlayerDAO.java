package DAO;

import Model.Player;
import Model.Round;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class PlayerDAO extends DAO {
    public PlayerDAO() {
        super();
    }

    public List<Player> getMetOpponents (Player player, Round round) {
        List<Player> opponents = new ArrayList<Player>();
        String sql = "select p.* "
                + "from tblMatchPlayer as mp1 "
                + "join tblMatchPlayer as mp2 "
                + "    on mp1.tblMatchID = mp2.tblMatchID "
                + "    and mp1.tblPlayerID != mp2.tblPlayerID "
                + "join tblMatch as m "
                + "    on mp1.tblMatchID = m.ID "
                + "join tblRound as r "
                + "    on m.tblRoundID = r.id "
                + "join tblPlayer as p "
                + "    on mp2.tblPlayerID = p.ID "
                + "where mp1.tblPlayerID = ? and r.roundNumber <= ? and r.tblSeasonID = 1";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setInt(1, player.getId());
            ps.setInt(2, round.getRoundNumber());
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int yearOfBirth = rs.getInt("yearOfBirth");
                String nationality = rs.getString("nationality");
                String notes = rs.getString("notes");
                float eloCoefficient = rs.getFloat("eloCofficient");
                int isUnpaired = rs.getInt("isUnpaired");

                Player opponent = new Player(id, name, nationality, notes, yearOfBirth, eloCoefficient, isUnpaired);

                opponents.add(opponent);
            }
        } catch(Exception e) {
            e.printStackTrace();
        }

        return opponents;
    }
}
