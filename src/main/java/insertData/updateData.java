package insertData;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class updateData {
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			String url="jdbc:postgresql://localhost:5433/learning_advjava";
			String username="postgres";
			String password="root";
			Connection connection=DriverManager.getConnection(url,username,password);
			String sql = "update employee set salary=999999 where id=100";
			Statement statement = connection.createStatement();
			statement.execute(sql);
			connection.close();
			System.out.println("updated successfully...");
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
