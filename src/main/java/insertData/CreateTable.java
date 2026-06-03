package insertData;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class CreateTable {
	public static void main(String [] args)throws SQLException {
		//Step 1: load or Register Driver
		try {
			Class.forName("org.postgresql.Driver");
			//Step 2: Establish Connection
			//String url=protocol:dbProviderName://localhost:PortNO/DbName?user&password;
			String url="jdbc:postgresql://localhost:5433/learning_advjava?user=postgres&password=root";
			
			Connection connection=DriverManager.getConnection(url);
			String sql="create table employee(id integer primary key, name character varying, salary bigint)";
			Statement statement=connection.createStatement();
			
			statement.execute(sql);
			System.out.println("Table has been Created");
			connection.close();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
}
