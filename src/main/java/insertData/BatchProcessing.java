package insertData;

import java.sql.*;

public class BatchProcessing {
	public static void main(String[] args) {
		try {
			Class.forName("org.postgresql.Driver");
			String url="jdbc:postgresql://localhost:5433/learning_advjava";
			String username="postgres";
			String password="root";
			
			Connection connection=DriverManager.getConnection(url,username,password);
			System.out.println("Connection Sucessfully");
			String sql="insert into employee values(?,?,?)";
			PreparedStatement ps= connection.prepareStatement(sql);
			ps.setInt(1, 101);
			ps.setString(2,"Batman");
			ps.setInt(3,12345);
			ps.addBatch();
			
			ps.setInt(1, 102);
			ps.setString(2,"Superman");
			ps.setInt(3,123456);
			ps.addBatch();
			
			ps.executeBatch();
			System.out.println("Data Saved");
			connection.close();
		} catch (ClassNotFoundException | SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
}
