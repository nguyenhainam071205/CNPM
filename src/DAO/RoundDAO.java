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
        List<Round> roundList = new ArrayList<>();
        String sql = "select * from tblRound order by roundNumber asc";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while(rs.next()) {
                int id = rs.getInt("id");
                int roundNumber = rs.getInt("roundNumber");
                Round round = new Round(id, roundNumber);
                roundList.add(round);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return roundList;
    }

    public void addNewRound(Round nextRound) {
        int roundNumber = nextRound.getRoundNumber();
        String sql = "INSERT INTO tblRound (roundNumber, tblSeasonID) VALUES (?, 1)";

        try {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setInt(1, roundNumber);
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
