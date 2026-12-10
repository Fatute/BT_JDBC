package ltweb.bt_jdbc.model;

import ltweb.bt_jdbc.util.SQLUtil;

import java.sql.*;

public class SQLGatewayDAO {
    public static String executeQuery(String sql) throws SQLException {
        String sqlResult = "";

        if (sql.trim().isEmpty()) {
            sql = "Select * from User_test";
        } else {
            sql = sql.trim();
        }
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            String type = sql.substring(0, 6);
            if (type.equalsIgnoreCase("select")) {
                ResultSet rs = stmt.executeQuery(sql);
                sqlResult = SQLUtil.getHTMLTable(rs);
            }
            else {
                int count = stmt.executeUpdate(sql);
                sqlResult = "<p>The statement executing successfully. <br>"
                        + count + " row(s) affected.</p>";
            }
        } catch (ClassNotFoundException e) {
            sqlResult = e.getMessage();
        }
        return sqlResult;
    }

    private static String getRequiredEnv(String name) {
        String value = System.getenv(name);
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Missing required environment variable: " + name);
        }
        return value;
    }

    public static Connection getConnection() throws SQLException, ClassNotFoundException {
        Connection conn = null;

        String url = getRequiredEnv("URL");
        String user = getRequiredEnv("USER");
        String password = getRequiredEnv("PASSWORD");

        Class.forName("org.postgresql.Driver");
        try {
            conn = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return conn;
    }

    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}