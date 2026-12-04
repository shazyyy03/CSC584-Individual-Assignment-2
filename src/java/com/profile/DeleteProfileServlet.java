
package com.profile;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/DeleteProfileServlet")
public class DeleteProfileServlet extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest request,
                          HttpServletResponse response)
            throws ServletException, IOException {

        String studentID = request.getParameter("studentID");

        Connection con = null;
        PreparedStatement pstmt = null;

        try {

            con = DBConnection.getConnection();

            String sql = "DELETE FROM PROFILE WHERE STUDENTID = ?";

            pstmt = con.prepareStatement(sql);
            pstmt.setString(1, studentID);

            pstmt.executeUpdate();

            response.sendRedirect("viewProfiles.jsp");

        } catch (SQLException e) {

            throw new ServletException("Unable to delete profile.", e);

        } finally {

            try {
                if (pstmt != null) pstmt.close();
                if (con != null) con.close();

            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
