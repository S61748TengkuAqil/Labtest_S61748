/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import model.SessionBean;

public class SessionDAO {

    Connection connection = null;
    private String jdbcURL = "jdbc:mysql://localhost:3306/drivesmart_db";
    private String jdbcUsername = "root";
    private String jdbcPassword = "admin";

    protected Connection getConnection() {
        Connection connection = null;
        try {
            Class.forName("com.mysql.jdbc.Driver");
            connection = DriverManager.getConnection(jdbcURL,
                    jdbcUsername, jdbcPassword);
        } catch (SQLException e) {
            e.printStackTrace();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
        }
        return connection;
    }

    public void bookSession(SessionBean session) {
        try (Connection connection = getConnection();
                PreparedStatement preparedStatement = connection.
                        prepareStatement("INSERT INTO training_sessions (student_name, branch_location, lesson_type, status) VALUES (?,?,?,?); ")) {
            preparedStatement.setString(1, session.getName());
            preparedStatement.setString(2, session.getBranch());
            preparedStatement.setString(3, session.getLesson());
            preparedStatement.setString(4, session.getStatus());
            System.out.println(preparedStatement);
            preparedStatement.executeUpdate();
        } catch (SQLException e) {
            printSQLException(e);
        }
    }

    public List< SessionBean> getAllSessions() {
        List< SessionBean> sessions = new ArrayList<>();
        try (Connection connection = getConnection();
                PreparedStatement preparedStatement = connection.
                        prepareStatement("select * from training_sessions");) {

            ResultSet rs = preparedStatement.executeQuery();

            while (rs.next()) {
                int id = rs.getInt("session_id");
                String name = rs.getString("student_name");
                String branch = rs.getString("branch_location");
                String lesson = rs.getString("lesson_type");
                String status = rs.getString("status");
                sessions.add(new SessionBean(id, name, branch, lesson, status));
            }

        } catch (SQLException e) {
            printSQLException(e);
        }
        return sessions;
    }

    private void printSQLException(SQLException ex) {
        for (Throwable e : ex) {
            if (e instanceof SQLException) {
                e.printStackTrace(System.err);
                System.err.println("SQLState: " + ((SQLException) e).getSQLState());
                System.err.println("Error Code: " + ((SQLException) e).getErrorCode());
                System.err.println("Message: " + e.getMessage());
                Throwable t = ex.getCause();
                while (t != null) {
                    System.out.println("Cause: " + t);
                    t = t.getCause();
                }
            }
        }
    }
}
