package com.crudoperation;
import java.sql.Connection;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class JdbcProject {

	public static void main(String[] args) throws Exception {
		Scanner sc=new Scanner(System.in);
		
		InsertOperation io=new InsertOperation();
		UpdateOperation uo=new UpdateOperation();
		DeleteOperation dop=new DeleteOperation();
		SelectOperation so=new SelectOperation();
		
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
           // sc.nextLine(); 
            
            switch(choice)
            {
            case 1:
            	io.insertData();
            	break;
            case 2:
            	uo.updateData();
            	break;
            case 3:
            	dop.deleteData();
        		break;
            case 4:
            	so.selectData();
        		break;
            default:
                System.out.println("Invalid choice.");
            }
            System.out.println("Do you want to continue? (yes/no): ");
            sc.nextLine();
            String userResponse = sc.nextLine();
            continueLoop = userResponse.equalsIgnoreCase("yes");
		}
		
	}
}
