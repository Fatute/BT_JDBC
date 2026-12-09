package ltweb.bt_jdbc.util;

import java.sql.*;

public class SQLUtil {

    public static String getHTMLTable(ResultSet rs) throws SQLException {
        StringBuilder htmlTable = new StringBuilder();
        ResultSetMetaData md = rs.getMetaData();
        int columnCount = md.getColumnCount();

        htmlTable.append("<table>");
        htmlTable.append("<tr>");
        for (int i = 1; i <= columnCount; i++) {
            htmlTable.append("<th>").append(md.getColumnName(i)).append("</th>");
        }
        htmlTable.append("</tr>");

        while (rs.next()) {
            htmlTable.append("<tr>");
            for (int i = 1; i <= columnCount; i++) {
                htmlTable.append("<td>").append(rs.getString(i)).append("</td>");
            }
            htmlTable.append("</tr>");
        }
        htmlTable.append("</table>");
        return htmlTable.toString();
    }
}
