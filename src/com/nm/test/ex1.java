package com.nm.test;
import java.sql.*;

public class ex1
{
	public static void main(String[] args)throws SQLException
	{
		Driver d = new oracle.jdbc.driver.OracleDriver();
		DriverManager.registerDriver(d);
		Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","makemytrip","navya123");
		Statement stmt = con.createStatement();
		int n = stmt.executeUpdate("insert into student values(105,'maya',22)");
		
		if(n>0)
		{
			System.out.println("record is inserted");
			
		}
		else
		{
			System.out.println("record insertion failed");
		}
		stmt.close();
		con.close();
		// TODO Auto-generated method stub

	}

}
