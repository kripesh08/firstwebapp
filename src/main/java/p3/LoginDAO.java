package p3;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import p2.DBConnect;
import p2.StudentDTO;

public class LoginDAO {
	public boolean checklogin(LoginDTO ob) throws Exception{
		Connection co = DBConnect.getConnection();
		PreparedStatement ps = co.prepareStatement("select * from login where uname = ? and pswd = ?");
		ps.setString(1, ob.getUname());
		ps.setString(2, ob.getPswd());
		ResultSet rs = ps.executeQuery();
		return rs.next();
	}
}
