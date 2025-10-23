package test1;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Aplicacion1 {
	
		public static void main(String[]args)throws SQLException{

			try (Connection connection = DriverManager.getConnection("jdbc:hsqldb:mem:mibase")) {
				System.out.println("connecction.isValid(0) = " +connection.isValid(0));
			}
		}
}

