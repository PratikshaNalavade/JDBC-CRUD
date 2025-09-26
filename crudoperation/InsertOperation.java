package com.crudoperation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Scanner;

public class InsertOperation {
	public void insertData() throws Exception{
		Connection con=ConnectionEx.getConnection();
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter ID:");
    	int id=sc.nextInt();
    	System.out.println("Enter Name:");
    	String name=sc.next();
    	System.out.println("Enter City:");
    	String city=sc.next();
    	
    	String insertQuery="insert into user(uid, uname,city) values(?,?,?)";
    	PreparedStatement insertstmt=con.prepareStatement(insertQuery);
    	
    	insertstmt.setInt(1, id);
    	insertstmt.setString(2, name);
    	insertstmt.setString(3, city);
    	
    	insertstmt.executeUpdate();
    	
    	System.out.println("Record Inserted Successfully");
    	
    	con.close();
	}

}
