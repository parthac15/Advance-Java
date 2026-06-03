package insertData;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class StoredProcedure {
	public static void main(String[] args) throws SQLException {
		try {
			Class.forName("org.postgresql.Driver");
			String url ="jdbc:postgresql://localhost:5433/learning_advjava";
			String user = "postgres";
			String pass = "root";
			Connection connection = DriverManager.getConnection(url, user, pass);
			String sql = "call new_employee(104,'Spiderman',123455)";
			CallableStatement cs = connection.prepareCall(sql);
			cs.execute();
			System.out.println("Completed");
			connection.close();
			
			
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

}