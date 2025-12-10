package com.nm.test;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import oracle.jdbc.driver.OracleDriver;

public class ex2
{
	public static void main(String[] args)throws SQLException
	{
		Driver d = new oracle.jdbc.driver.OracleDriver();
		DriverManager.registerDriver(d);
		Connection con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","makemytrip","navya123");
		Statement stmt = con.createStatement();
		int n = stmt.executeUpdate("insert into student values(104,'kavya',24)");
			
		if(n>0)
			{
			System.out.println("record is inserted");
			}
		else
			{
				System.out.println("record is not inserted");
			}
		stmt.close();
		con.close();
		
		}
		// TODO Auto-generated method stub
}


