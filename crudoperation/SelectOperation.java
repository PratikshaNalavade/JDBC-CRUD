package com.crudoperation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class SelectOperation {
	public void selectData() throws Exception{
		Connection con=ConnectionEx.getConnection();
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter ID:");
    	int selectId=sc.nextInt();
    	
    	String selectQuery="Select * from user where uid=?";
    	PreparedStatement selectstmt=con.prepareStatement(selectQuery);
    	
    	selectstmt.setInt(1, selectId);
    	ResultSet rs=selectstmt.executeQuery();
		while(rs.next())
		{
			int uid=rs.getInt("uid");
			String selectname=rs.getString("uname");
			String selectcity=rs.getString("city");
			System.out.println(uid+" "+selectname+" "+selectcity);
		}
	}

}
