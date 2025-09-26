package com.crudoperation;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

import com.crudoperation.ConnectionEx;

public class JDBCProjectEx {

	public static void main(String[] args) throws Exception {
		Scanner sc = new Scanner(System.in);
		Connection con=ConnectionEx.getConnection();
		boolean continueLoop = true;
		while(continueLoop)
		{
			System.out.println("\nChoose an operation:");
            System.out.println("1. Insert");
            System.out.println("2. Update");
            System.out.println("3. Delete");
            System.out.println("4. Select");
            
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();
            switch(choice)
            {
            case 1:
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
            	break;
            	
            case 2:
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
        		break;
        		
            case 3:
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
        		break;
        	
            case 4:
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
        		break;
            default:
                System.out.println("Invalid choice.");
            }
            System.out.println("Do you want to continue? (yes/no): ");
            sc.nextLine();
            String userResponse = sc.nextLine();
            continueLoop = userResponse.equalsIgnoreCase("yes");
            }
		con.close();
	}
}


