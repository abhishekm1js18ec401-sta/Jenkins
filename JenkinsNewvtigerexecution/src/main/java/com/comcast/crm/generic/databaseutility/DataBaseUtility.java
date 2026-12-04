package com.comcast.crm.generic.databaseutility;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.openqa.selenium.remote.service.DriverCommandExecutor;

public class DataBaseUtility {
Connection con;

public void getDbConnection(String url,String username,String password) {
	try {
//		Driver driver=new Driver();
//		DriverManager.registerDriver(driver);
		
		con=DriverManager.getConnection(url,username,password);
		
	}catch(Exception e) {
	}
}

public void getDbConnection() throws SQLException {
	try {
//		Driver driver=new Driver();
//		DriverManager.registerDriver(driver);
		
		con=DriverManager.getConnection("jdbc:mysql://localhost:3306/projects","root","root");
		
	}catch(Exception e) {
	}
}

public void closeDbConnection() {
	try {
		con.close();
		
	}catch(Exception e) {
	}
}

public ResultSet excecuteSelectQuery(String query) 
{
	ResultSet result=null;
	try {
		Statement start=con.createStatement();
		result=start.executeQuery(query);
	}catch(Exception e) {
	}
	return result;
	
}

public int excecuteNonSelectQuery(String query) {
	int result=0;
	try {
		Statement start=con.createStatement();
		result=start.executeUpdate(query);
	}catch(Exception e) {
	}
	return result;
	
}
}
