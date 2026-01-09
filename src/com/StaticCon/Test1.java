package com.StaticCon;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
public class Test1 {
	
	public static Connection myCon() {
		//Static Connection
		Connection con=null;
		try {
			//Step1: Create Object for Driver Class
			com.mysql.cj.jdbc.Driver d=new com.mysql.cj.jdbc.Driver();
			//Step2: Register With DriverManager
			DriverManager.registerDriver(d);
			//Step3: DriverManger will Connection
			// Url, Username, Password
			String url="jdbc:mysql://localhost:3306/ksrm";
			String user="root";
			String pass="root";
			con=DriverManager.getConnection(url, user, pass);
		}catch (Exception e) {
			e.printStackTrace();
		}
		return con;
	}
	public static int insert() {
		int res=0;
		Connection con=Test1.myCon();
		try {
		String sql1="insert into students values(?,?,?,?)";
		
		PreparedStatement pst=con.prepareStatement(sql1);
		pst.setInt(1, 102);
		pst.setString(2, "Raj");
		pst.setInt(3, 12);
		pst.setString(4, "F");
		
		res=pst.executeUpdate();
		
		
		}catch (Exception e) {
			e.printStackTrace();
		}
		return res;
	}
	
	
	public static void main(String[] args) {
		Connection con=Test1.myCon();
		System.out.println(con);
		int res=Test1.insert();
		System.out.println("Record Insert Successfully: "+ res);
	}

}

