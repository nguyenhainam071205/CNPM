package DAO;

import Model.Round;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class RoundDAO extends DAO {
    public RoundDAO() {
        super();
    }

    public List<Round> getRoundList() {
        List<Round> roundList = new ArrayList<Round>();
        String sql = "SELECT * FROM tblround ORDER BY roundNumber ASC";

        try {
            PreparedStatement ps  = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            while(rs.next()) {
                Round round = new Round();
                round.setId(rs.getInt("id"));
                round.setRoundNumber(rs.getInt("roundnumber"));
                round.setSeasonID(rs.getInt("tblseasonid"));
                roundList.add(round);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return roundList;
    }

    public void addNewRound(Round nextRound) {
        int roundNumber = nextRound.getRoundNumber();
        int seasonID = nextRound.getSeasonID();

        String sql = "INSERT INTO tblRound (roundNumber, tblSeasonID) VALUES (?, ?)";

        try {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, roundNumber);
            ps.setInt(2, seasonID);
            ps.executeUpdate();

            ResultSet keys = ps.getGeneratedKeys();
            keys.next();
            int generatedId = keys.getInt(1);
            nextRound.setId(generatedId);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
