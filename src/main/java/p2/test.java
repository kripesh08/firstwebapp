package p2;

public class test {
	public static void main(String[] args) {
		try {
			DBConnect.getConnection();
			System.out.println("Connection successful");
		}
		catch(Exception e){
			System.out.println(e.getMessage());
		}
	}

}
