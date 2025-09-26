package com.crudoperation;

import java.sql.Connection;
import java.sql.DriverManager;

public class ConnectionEx {
	public static Connection getConnection() throws Exception {
                           

        return DriverManager.getConnection("jdbc:mysql://localhost:3306/KIRANACADEMY?useSSL=false", "root", "root");
    }

}
