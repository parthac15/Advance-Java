package insertData;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class deleteData {
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			String url="jdbc:postgresql://localhost:5433/learning_advjava";
			String username="postgres";
			String password="root";
			Connection connection=DriverManager.getConnection(url,username,password);
			String sql = "delete from student where id=99";
			Statement statement = connection.createStatement();
			statement.execute(sql);
			connection.close();
			System.out.println("deleted successfully...");
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}
}
