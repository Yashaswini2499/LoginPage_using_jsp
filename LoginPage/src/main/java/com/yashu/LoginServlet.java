package com.yashu;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/LoginServlet")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    public LoginServlet() {
        super();
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        String n = request.getParameter("txtName");
        String p = request.getParameter("txtPwd");

        try {
            // Load MySQL Driver
            Class.forName("com.mysql.cj.jdbc.Driver");

            // Connect to your database 'logindetails'
            Connection con = DriverManager.getConnection(
                    "jdbc:mysql://localhost:3306/logindetails?useSSL=false&serverTimezone=UTC",
                    "root",
                    "Yashu@2499");

            // Prepare SQL query
            PreparedStatement ps = con.prepareStatement(
                    "SELECT uname FROM login WHERE uname = ? AND password = ?");
            ps.setString(1, n);
            ps.setString(2, p);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                // Success → forward to welcome.jsp
                RequestDispatcher rd = request.getRequestDispatcher("welcome.jsp");
                rd.forward(request, response);
            } else {
                // Failure → show error message
                out.println("<font color='red' size='5'>Login Failed!<br></font>");
                out.println("<a href='login.jsp'>TRY AGAIN</a>");
            }

            rs.close();
            ps.close();
            con.close();

        } catch (ClassNotFoundException e) {
            out.println("<h3 style='color:red'>Error: MySQL Driver not found!</h3>");
            e.printStackTrace(out);
        } catch (SQLException e) {
            out.println("<h3 style='color:red'>Database Error: " + e.getMessage() + "</h3>");
            e.printStackTrace(out);
        }
    }
}
