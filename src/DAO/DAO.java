package DAO;

import java.sql.Connection;
import java.sql.DriverManager;

public class DAO {
    protected Connection connection;
    private String stringURL = "jdbc:mysql://localhost:3306/chess_tournament";
    private String user = "root";
    private String password = "namdeptraivcl1@.";

    public DAO() {
        try {
            connection = DriverManager.getConnection(stringURL, user, password);
        } catch (Exception e) {
            System.out.println("Error");
            e.printStackTrace();
        }
    }
}
