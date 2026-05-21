package DAO;

import Model.Match;
import Model.Round;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

public class MatchDAO extends DAO {
    public MatchDAO() {
        super();
    }

    public void addNewMatchList(Round nextRound) {
        int roundID = nextRound.getId();
        List<Match> matchList = nextRound.getMatchList();

        String sql = "insert into tblMatch(tableName, tblRoundID) values (?, ?)";

        try {
            for (Match match : matchList) {
                PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
                ps.setString(1, match.getTableName());
                ps.setInt(2, nextRound.getId());
                ps.executeUpdate();

                ResultSet keys = ps.getGeneratedKeys();
                keys.next();
                int generatedId = keys.getInt(1);
                match.setId(generatedId);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }


    }
}
