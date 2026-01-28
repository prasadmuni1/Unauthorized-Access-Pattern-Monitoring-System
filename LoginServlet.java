package com.security.controller;

import java.io.IOException;
import java.sql.*;
import com.security.util.DBConnection;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class LoginServlet extends HttpServlet {

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
	        throws ServletException, IOException {

	    response.setContentType("text/html");
	    
	 

	    String username = request.getParameter("username");
	    String password = request.getParameter("password");

	    System.out.println("USERNAME: " + username);
	    System.out.println("PASSWORD: " + password);

	    try {
	        Connection con = DBConnection.getConnection();
	        
	        String sql = "SELECT * FROM users WHERE username = ? AND password = ?";
	        

	        PreparedStatement ps = con.prepareStatement(sql);
	        ps.setString(1, username);
	        ps.setString(2, password);

	        ResultSet rs = ps.executeQuery();

	        if ("Prasad".equals(username) && "Prasad123".equals(password)) {
	            System.out.println("LOGIN SUCCESS");
	            response.sendRedirect("dashboard.jsp");
	        } else {
	            //System.out.println("LOGIN FAILED");
	            //response.sendRedirect("error.jsp");

	        	    // 1️⃣ Insert FAILED login activity
	        String insertSql ="INSERT INTO login_activity (username, status, login_time) " +"VALUES (?, 'FAILED', NOW())";

	        	    PreparedStatement psInsert = con.prepareStatement(insertSql);
	        	    psInsert.setString(1, username);
	        	    psInsert.executeUpdate();

	        	    // 2️⃣ Count failed attempts in last 5 minutes
	        	    String countSql =
	        	        "SELECT COUNT(*) FROM login_activity " +
	        	        "WHERE username = ? AND status = 'FAILED' " +
	        	        "AND login_time >= DATE_SUB(NOW(), INTERVAL 5 MINUTE)";

	        	    PreparedStatement psCount = con.prepareStatement(countSql);
	        	    psCount.setString(1, username);
	        	    ResultSet rsCount = psCount.executeQuery();

	        	    if (rsCount.next()) {
	        	        int failCount = rsCount.getInt(1);
	        	        System.out.println("FAILED ATTEMPTS (5 MIN): " + failCount);

	        	        // 3️⃣ Mark suspicious if >= 3
	        	        if (failCount >= 3) {
	        	            String suspiciousSql =
	        	                "UPDATE login_activity SET suspicious = TRUE " +
	        	                "WHERE username = ? " +
	        	                "ORDER BY login_time DESC LIMIT 1";

	        	            PreparedStatement psSusp = con.prepareStatement(suspiciousSql);
	        	            psSusp.setString(1, username);
	        	            psSusp.executeUpdate();

	        	            System.out.println("⚠ SUSPICIOUS LOGIN DETECTED");
	        	        }
	        	    }

	        	    // 4️⃣ Redirect as usual
	        	    response.sendRedirect("error.jsp");
	        	}
	           

	    } catch (Exception e) {
	        e.printStackTrace(); 
	    }
	    
	    }
}





