package insertData;

import java.sql.Statement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class insertData {
	public static void main(String [] args)throws SQLException {
		//Step 1: load or Register Driver
		try {
			Class.forName("org.postgresql.Driver");
			//Step 2: Establish Connection
			//String url=protocol:dbProviderName://localhost:PortNO/DbName
			String url="jdbc:postgresql://localhost:5433/learning_advjava";
			String user="postgres";
			String password="root";
			Connection connection=DriverManager.getConnection(url,user,password);
			String sql="insert into employee values(100,'Parthiban',5000000)";
			Statement statement=connection.createStatement();
			
			statement.execute(sql);
			connection.close();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
}
