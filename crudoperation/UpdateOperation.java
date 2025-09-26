package com.crudoperation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class UpdateOperation {
	public void updateData() throws Exception{
		Connection con=ConnectionEx.getConnection();
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter name:");
    	String updateName=sc.next();
    	System.out.println("Enter city:");
    	String updateCity=sc.next();
    	System.out.println("Enter ID:");
    	int updateId=sc.nextInt();
    	
    	String updateQuery="Update user set uname=?, city=? where uid=?";
    	PreparedStatement updatestmt=con.prepareStatement(updateQuery);
    	
    	updatestmt.setString(1, updateName);
    	updatestmt.setString(2, updateCity);
    	updatestmt.setInt(3, updateId);
    	
    	int rowsUpdate=updatestmt.executeUpdate();
		if(rowsUpdate>0)
		{
			System.out.println("Record update sucessfully");
		}
		else
		{
			System.out.println("Record not found");
		}
		con.close();
	}

}
