package DAO;

import Model.User;

import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class UserDAO extends DAO {
    public UserDAO() {
        super();
    }

    public boolean checkLogin(User user) {
        boolean result = true;
        String sql = "select * from tblUser where username = ? and password = ?";

        try {
            PreparedStatement ps = connection.prepareStatement(sql);
            ps.setString(1, user.getUsername());
            ps.setString(2, user.getPassword());

            ResultSet rs = ps.executeQuery();
            if(rs.next()) {
                int id = rs.getInt("id");
                String fullname = rs.getString("fullname");
                String role = rs.getString("role");
                user.setId(id);
                user.setFullname(fullname);
                user.setRole(role);
                result = true;
            }
        } catch(Exception e) {
            e.printStackTrace();
        }

        return result;
    }
}
