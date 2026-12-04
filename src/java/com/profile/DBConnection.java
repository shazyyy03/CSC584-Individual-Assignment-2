
package com.profile;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    public static Connection getConnection() throws SQLException {

        try {
            Class.forName("org.apache.derby.jdbc.ClientDriver");

            return DriverManager.getConnection(
                "jdbc:derby://localhost:1527/StudentProfilesDB",
                "app",
                "app"
            );

        } catch (ClassNotFoundException e) {
            throw new SQLException("Derby driver not found.", e);
        }
    }
}
