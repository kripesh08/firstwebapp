package p2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class StudentDAO {
	public List<StudentDTO> getAllStudents() throws Exception{
		Connection co = DBConnect.getConnection();
		PreparedStatement ps = co.prepareStatement("select * from studentdetails");
		ResultSet rs = ps.executeQuery();
		List<StudentDTO> l1=new ArrayList<>();
		while(rs.next()) {
			StudentDTO ob = new StudentDTO();
			ob.setStudentid(rs.getInt(1));
			ob.setFirstname(rs.getString(2));
			ob.setLastname(rs.getString(3));
			ob.setStudentdob(rs.getString(4));
			l1.add(ob);
		}
		return l1;
	}
	
	public void insertStudents(StudentDTO ob) throws Exception{
		Connection co = DBConnect.getConnection();
		PreparedStatement ps = co.prepareStatement("insert into studentdetails values (?,?,?,?)");
		ps.setInt(1, ob.getStudentid());
		ps.setString(2, ob.getFirstname());
		ps.setString(3, ob.getLastname());
		ps.setString(4, ob.getStudentdob());
		ps.executeUpdate();
	}
	
	public void updateStudents(StudentDTO ob1) throws Exception{
		Connection co = DBConnect.getConnection();
		PreparedStatement ps = co.prepareStatement("update studentdetails set studentid=?, firstname=?, Lastname=?, studentdob=? where studentid=?");
		ps.setInt(1, ob1.getStudentid());
		ps.setString(2, ob1.getFirstname());
		ps.setString(3, ob1.getLastname());
		ps.setString(4, ob1.getStudentdob());
		ps.setInt(5, ob1.getStudentid());
		ps.executeUpdate();
	}
	
	public void deleteStudents(int studentid) throws Exception{
		Connection co = DBConnect.getConnection();
		PreparedStatement ps = co.prepareStatement("delete from studentdetails where studentid=?");
		ps.setInt(1, studentid);
		ps.executeUpdate();
	}
	
}
