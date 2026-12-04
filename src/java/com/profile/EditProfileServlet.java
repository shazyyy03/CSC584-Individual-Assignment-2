package com.profile;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/EditProfileServlet")
public class EditProfileServlet extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String studentID =
                request.getParameter("studentID");

        if (studentID == null
                || studentID.trim().isEmpty()) {

            response.sendRedirect("viewProfiles.jsp");
            return;
        }

        String sql =
                "SELECT * FROM PROFILE "
                + "WHERE STUDENTID = ?";

        try (
            Connection con =
                    DBConnection.getConnection();

            PreparedStatement pstmt =
                    con.prepareStatement(sql)
        ) {
            pstmt.setString(1, studentID);

            try (
                ResultSet rs =
                        pstmt.executeQuery()
            ) {
                if (rs.next()) {

                    request.setAttribute(
                            "studentID",
                            rs.getString("STUDENTID"));

                    request.setAttribute(
                            "name",
                            rs.getString("NAME"));

                    request.setAttribute(
                            "programme",
                            rs.getString("PROGRAMME"));

                    request.setAttribute(
                            "email",
                            rs.getString("EMAIL"));

                    request.setAttribute(
                            "hobbies",
                            rs.getString("HOBBIES"));

                    request.setAttribute(
                            "introduction",
                            rs.getString("INTRODUCTION"));

                    request.getRequestDispatcher(
                            "/editProfile.jsp")
                            .forward(request, response);

                } else {

                    response.sendError(
                            HttpServletResponse.SC_NOT_FOUND,
                            "Profile not found.");
                }
            }

        } catch (SQLException e) {

            throw new ServletException(
                    "Unable to retrieve profile.",
                    e);
        }
    }

    @Override
    protected void doPost(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        request.setCharacterEncoding("UTF-8");

        String studentID =
                request.getParameter("studentID");

        String name =
                request.getParameter("name");

        String programme =
                request.getParameter("programme");

        String email =
                request.getParameter("email");

        String hobbies =
                request.getParameter("hobbies");

        String introduction =
                request.getParameter("introduction");

        if (isEmpty(studentID)
                || isEmpty(name)
                || isEmpty(programme)
                || isEmpty(email)) {

            response.sendError(
                    HttpServletResponse.SC_BAD_REQUEST,
                    "Student ID, name, programme and email are required.");

            return;
        }

        String sql =
                "UPDATE PROFILE "
                + "SET NAME = ?, "
                + "PROGRAMME = ?, "
                + "EMAIL = ?, "
                + "HOBBIES = ?, "
                + "INTRODUCTION = ? "
                + "WHERE STUDENTID = ?";

        try (
            Connection con =
                    DBConnection.getConnection();

            PreparedStatement pstmt =
                    con.prepareStatement(sql)
        ) {
            pstmt.setString(1, name.trim());
            pstmt.setString(2, programme.trim());
            pstmt.setString(3, email.trim());
            pstmt.setString(4, clean(hobbies));
            pstmt.setString(5, clean(introduction));
            pstmt.setString(6, studentID.trim());

            int rowsUpdated =
                    pstmt.executeUpdate();

            if (rowsUpdated == 0) {

                response.sendError(
                        HttpServletResponse.SC_NOT_FOUND,
                        "Profile not found.");

                return;
            }

            response.sendRedirect(
                    "viewProfiles.jsp?updated=true");

        } catch (SQLException e) {

            throw new ServletException(
                    "Unable to update profile.",
                    e);
        }
    }

    private boolean isEmpty(String value) {

        return value == null
                || value.trim().isEmpty();
    }

    private String clean(String value) {

        if (value == null) {
            return "";
        }

        return value.trim();
    }
}