package com.crudoperation;

import java.sql.Connection;

import java.sql.PreparedStatement;
import java.util.Scanner;

public class DeleteOperation {
	public void deleteData() throws Exception{
		Connection con=ConnectionEx.getConnection();
		Scanner sc=new Scanner(System.in);
		
		System.out.println("Enter ID:");
    	int delId=sc.nextInt();
    	
    	String deleteQuery="Delete from user where uid=?";
    	
    	PreparedStatement deletestmt=con.prepareStatement(deleteQuery);
    	deletestmt.setInt(1, delId);
    	
    	int rowsDelete = deletestmt.executeUpdate();
		
		if (rowsDelete > 0) {
            System.out.println("Record with ID " + delId + " deleted successfully.");
        } else {
            System.out.println("No record found with ID " + delId + ".");
        }
		con.close();
	}

}
