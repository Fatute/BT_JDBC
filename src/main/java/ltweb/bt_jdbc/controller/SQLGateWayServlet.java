package ltweb.bt_jdbc.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import ltweb.bt_jdbc.util.DBConnection;
import ltweb.bt_jdbc.util.SQLUtil;
import java.io.IOException;
import java.sql.*;

@WebServlet("/gateway")
public class SQLGateWayServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        String statement = request.getParameter("statement");

        String sqlResult = "";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement()){
            if (statement == null || statement.trim().isEmpty()) {
                statement = "select * from User_test";
            } else {
                statement = statement.trim();
            }
            String type = statement.substring(0, 6);
            if (type.equalsIgnoreCase("select")) {
                ResultSet rs = stmt.executeQuery(statement);
                sqlResult = SQLUtil.getHTMLTable(rs);
                rs.close();
            } else {
                int i = stmt.executeUpdate(statement);

                if (i == 0) {
                    sqlResult = "<p>The statement execute successfully.</p>";
                } else {
                    sqlResult = "<p>The statement execute successfully.<br>" + i + " row(s) affected.</p>";
                }
            }
            stmt.close();
            conn.close();
        } catch  (ClassNotFoundException e) {
            sqlResult = "<p> Error loading database driver: <br>" + e.getMessage() + "</p>";
        } catch (SQLException e){
            sqlResult = "<p> Error executing sql statement: " + e.getMessage() + "</p>";
        }

        HttpSession session = request.getSession();
        session.setAttribute("sqlResult", sqlResult);
        session.setAttribute("statement", statement);

        String url = "/index.jsp";
        getServletContext().getRequestDispatcher(url).forward(request, response);
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doPost(request, response);
    }
}
