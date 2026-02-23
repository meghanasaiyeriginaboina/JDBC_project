package jdbc_connectivities;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class crud_operations {
	private static final String Driver = "com.mysql.cj.jdbc.Driver";
	private static final String url = "jdbc:mysql://localhost:3306/crud";
	private static final String username = "root";
	private static final String password = "root";

	public static void main(String[] args) {
		int ch;
		do {
			Scanner src = new Scanner(System.in);
			displayparties();
			ch = Integer.parseInt(src.next());

			switch (ch) {
			case 1:
				insertion();
				break;
			case 2:
				delete_pin_no();
				break;
			case 3:
				update_by_pinno();
				break;
			case 4:
				student_details_by_pinno();
				break;
			case 5:
				getall_studentsdetails();
				break;
			case 6:
				login();
				break;
			default:
				System.out.println("error");
				break;
			}
		} while (ch > 0);
	}

	private static void login() {
		try {
			Scanner src = new Scanner(System.in);
			Class.forName(Driver);
			Connection conn = DriverManager.getConnection(url, username, password);
			String sql="select * from register where email=? & password=?";
			PreparedStatement pmst = conn.prepareStatement(sql);
			System.out.println("Enter new email");
			pmst.setString(1, src.nextLine());
			System.out.println("Enter new password");
			pmst.setString(2, src.nextLine());
			int i =pmst.executeUpdate();
			if(i>0) {
				System.out.println("login successful");
			}
			else {
			System.out.println("login unsuccessful");
			}
			
			pmst.close();
			conn.close();

		} catch (Exception e) {
			e.printStackTrace();

		}
	}

	private static void getall_studentsdetails() {
		try {
			Scanner src = new Scanner(System.in);
			Class.forName(Driver);
			Connection conn = DriverManager.getConnection(url, username, password);
			String sql="select * from register ";
			PreparedStatement pmst = conn.prepareStatement(sql);
			ResultSet rs =pmst.executeQuery();
			while(rs.next()) {
				System.out.println("idregister:"+rs.getInt("idregister"));
				System.out.println("pinregister:"+rs.getString("pinregister"));
				System.out.println("emailregister:"+rs.getString("emailregister"));
				System.out.println("passwordregister:"+rs.getString("passwordregister"));
			}
			
			pmst.close();
			conn.close();
		} catch (Exception e) {
			e.printStackTrace();

		}
	}

	private static void student_details_by_pinno() {
		try {
			Scanner src = new Scanner(System.in);
			Class.forName(Driver);
			Connection conn = DriverManager.getConnection(url, username, password);
			String sql="select * from register where pinregister=?";
			PreparedStatement pmst = conn.prepareStatement(sql);
			System.out.println("Enter pinnum");
			pmst.setString(1, src.nextLine());
			ResultSet rs=pmst.executeQuery();
			while(rs.next()) {
				System.out.println("idregister:"+rs.getInt("idregister"));
				System.out.println("pinregister:"+rs.getString("pinregister"));
				System.out.println("emailregister:"+rs.getString("emailregister"));
				System.out.println("passwordregister:"+rs.getString("passwordregister"));
			}
			
			pmst.close();
			conn.close();

		} catch (Exception e) {
			e.printStackTrace();

		}
	}

	private static void update_by_pinno() {
		try {
			Scanner src = new Scanner(System.in);
			Class.forName(Driver);
			Connection conn = DriverManager.getConnection(url, username, password);
			String sql="update register set  pinregister=?,emailregister=?,passwordregister=? where pinregister=?";
			PreparedStatement pmst = conn.prepareStatement(sql);
			System.out.println("Enter new pinnum");
			pmst.setString(1, src.nextLine());
			System.out.println("Enter new email");
			pmst.setString(2, src.nextLine());
			System.out.println("Enter new password");
			pmst.setString(3, src.nextLine());
			System.out.println("Enter old pinnum");
			pmst.setString(4, src.nextLine());
			int i=pmst.executeUpdate();
			if(i>0) {
				System.out.println("Data updated");
			}
			else {
			System.out.println("Data not updated");
			}
			
			pmst.close();
			conn.close();

		} catch (Exception e) {
			e.printStackTrace();

		}
	}

	
	private static void delete_pin_no() {
		try {
			Scanner src = new Scanner(System.in);
			Class.forName(Driver);
			Connection conn = DriverManager.getConnection(url, username, password);
			String sql="delete from register where pinregister=?";
			PreparedStatement pmst = conn.prepareStatement(sql);
			System.out.println("Enter pinnum");
			pmst.setString(1, src.nextLine());
			int i=pmst.executeUpdate();
			if(i==1) {
				System.out.println("Data deleted successfully");
			}
			else {
			System.out.println("error");
			}
			
			pmst.close();
			conn.close();
		} catch (Exception e) {
			e.printStackTrace();

		}
	}

	private static void insertion() {
		try {
			Scanner src = new Scanner(System.in);
			Class.forName(Driver);
			Connection conn = DriverManager.getConnection(url, username, password);
			String sql="insert into register(pinregister,emailregister,passwordregister)values(?,?,?)";
			PreparedStatement pmst = conn.prepareStatement(sql);
			System.out.println("Enter pinnum");
			pmst.setString(1, src.nextLine());
			System.out.println("Enter email");
			pmst.setString(2, src.nextLine());
			System.out.println("Enter password");
			pmst.setString(3, src.nextLine());
			int i=pmst.executeUpdate();
			if(i>0) {
				System.out.println("Data inserted");
			}
			else {
			System.out.println("Data not inserted");
			}
			
			pmst.close();
			conn.close();

		} catch (Exception e) {
			e.printStackTrace();

		}
	}

	private static void displayparties() {
		System.out.println("Enter student details");
		System.out.println("\t1.insertion");
		System.out.println("\t2.delete pin no");
		System.out.println("\t3.update by pin no");
		System.out.println("\t4.student details by pin no");
		System.out.println("\t5.get all students details");
		System.out.println("\t6.login");

	}

}
