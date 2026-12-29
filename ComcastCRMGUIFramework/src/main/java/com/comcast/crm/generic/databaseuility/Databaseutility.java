package com.comcast.crm.generic.databaseuility;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.jdbc.Driver;

public class Databaseutility {
	Connection con;
	
		public void getDBConnection(String url, String username, String password) throws SQLException {
		try {
		Driver driver = new Driver();
		DriverManager.registerDriver(driver);
	
        con= DriverManager.getConnection(url,username,password);
		}
		catch(Exception e) {}
		}
	
	
		public void getDBConnection() throws SQLException {
			try {
		Driver driver = new Driver();
		DriverManager.registerDriver(driver);
		
		 con= DriverManager.getConnection("jdbc:mysql://localhost:3306","root","root");
			}
			catch(Exception e) {	}
			
		}
		
		public void closeDBConnection() throws SQLException {
		try {
			
		}catch(Exception e) {}
		con.close();
		
	}
		public ResultSet executeSelectSelectQuery(String query)  {
		ResultSet resultset=null;
		try {
		Statement stat= con.createStatement();
		 resultset= stat.executeQuery(query);
		}
		catch(Exception e) {}
		return resultset;
		
	}
	
		public int executeNonSelectQuery1(String query) {
		int result= 0;
		try {
			Statement stat= con.createStatement();
			  result= stat.executeUpdate(query);
			}
			catch(Exception e) {}
		return result;
		
	}
	
	
}

