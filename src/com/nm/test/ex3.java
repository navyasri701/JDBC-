package com.nm.test;
import java.sql.*;
public class ex3 {

	public static void main(String[] args) {
		Connection con = null;
		Statement stmt = null;
		ResultSet rs = null;
		
		try
		{
			Driver d = new oracle.jdbc.driver.OracleDriver();
			DriverManager.registerDriver(d);
			con = DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:xe","makemytrip","navya123");
			stmt = con.createStatement();
			rs = stmt.executeQuery("select * from student");
			
			System.out.println("-----------------------------");
			System.out.println("s_id\ts_name\tage");
			while(rs.next())
			{
				System.out.print(rs.getInt("S_ID")+"\t");
				System.out.print(rs.getString("S_NAME")+"\t");
				System.out.println(rs.getInt("AGE"));
			
			}
			System.out.println("------------------------");
			
		}
		catch(SQLException e)
		{
			e.printStackTrace(); // prints execption discription
		}
		finally
		{
			try {
				if(rs != null)
				{
					rs.close();
					
				}
				if(stmt != null)
				{
					stmt.close();
				}
				if(con != null)
				{
					con.close();
				}
				
			}
			catch(SQLException e)
			{
				
			}
			
			
		}
		// TODO Auto-generated method stub

	}

}
