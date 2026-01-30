package p2;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBConnect {
	public static Connection con = null;
	public static Connection getConnection() throws Exception{
		if(con == null) {
			Class.forName("com.mysql.cj.jdbc.Driver");
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/school","root","root@39");
		}
		return con;
	}
}
