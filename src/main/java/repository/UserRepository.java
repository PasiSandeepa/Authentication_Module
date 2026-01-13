package repository;

import db.DBConnection;
import model.Users;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserRepository {

    public Users getUserByEmail(String email) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "SELECT * FROM users WHERE email = ?";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setString(1, email);
        ResultSet resultSet = pstm.executeQuery();

        if (resultSet.next()) {
            return new Users(
                    resultSet.getString("first_name"),
                    resultSet.getString("last_name"),
                    resultSet.getString("email"),
                    resultSet.getString("password")
            );
        }
        return null;
    }
    public boolean saveUser(Users user) throws SQLException, ClassNotFoundException {
        Connection connection = DBConnection.getInstance().getConnection();
        String sql = "INSERT INTO users (first_name, last_name, email, password) VALUES (?, ?, ?, ?)";
        PreparedStatement pstm = connection.prepareStatement(sql);
        pstm.setString(1, user.getFirstName());
        pstm.setString(2, user.getLastName());
        pstm.setString(3, user.getEmail());
        pstm.setString(4, user.getPassword());

        return pstm.executeUpdate() > 0;
    }
}
