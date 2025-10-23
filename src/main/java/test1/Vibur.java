package test1;

import java.sql.Connection;
import java.sql.SQLException;
import org.vibur.dbcp.ViburDBCPDataSource;

public class Vibur {
	
		public static void main(String[]args)throws SQLException{
			
			ViburDBCPDataSource ds = new ViburDBCPDataSource();
	        ds.setJdbcUrl("jdbc:hsqldb:mem:mibase");
	        ds.setUsername("sa");
	        ds.setPassword("");
	        ds.start();
	        
			try (Connection connection = ds.getConnection()) {
				System.out.println("connecction.isValid(0) = " +connection.isValid(0));
			}
			ds.close();
		}
}
