package p2;

public class StudentDTO {
	private int studentid;
	private String firstname;
	private String Lastname;
	private String studentdob;
	
	public int getStudentid() {
		return studentid;
	}
	public void setStudentid(int studentid) {
		this.studentid = studentid;
	}
	public String getFirstname() {
		return firstname;
	}
	public void setFirstname(String firstname) {
		this.firstname = firstname;
	}
	public String getLastname() {
		return Lastname;
	}
	public void setLastname(String lastname) {
		Lastname = lastname;
	}
	public String getStudentdob() {
		return studentdob;
	}
	public void setStudentdob(String studentdob) {
		this.studentdob = studentdob;
	}
}
