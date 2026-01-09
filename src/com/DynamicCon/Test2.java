package com.DynamicCon;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Scanner;

public class Test2 {
	public static Connection mycon() {
		Connection con=null;
		try {
			//Dynamic Conn
			Class.forName("com.mysql.cj.jdbc.Driver");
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
		Connection con=Test2.mycon();
		try {
			InputStreamReader isr=new InputStreamReader(System.in);
			BufferedReader br=new BufferedReader(isr);
			System.out.println("Enter Student Id:");
			int std_id=Integer.parseInt(br.readLine());
			System.out.println("Enter Student Name:");
			String std_name=br.readLine();
			System.out.println("Enter Student Email:");
			String std_email=br.readLine();
			
			System.out.println("Enter Student Branch:");
			String std_branch=br.readLine();
			
			System.out.println("Enter Student age:");
			byte std_age=Byte.parseByte( br.readLine());
			
			System.out.println("Enter Student Gender:");
			String std_gender= br.readLine();
			
			String qry1="insert into new_student values(?,?,?,?,?,?)";
			PreparedStatement pst=con.prepareStatement(qry1);
			pst.setInt(1, std_id);
			pst.setString(2, std_name);
			pst.setString(3, std_email);
			pst.setString(4, std_branch);
			pst.setByte(5, std_age);
			pst.setString(6, std_gender);
			
			res=pst.executeUpdate();
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return res;
	}
	public static int update() {
		int res=0;
		Connection con=Test2.mycon();
		try {
			InputStreamReader isr=new InputStreamReader(System.in);
			BufferedReader br=new BufferedReader(isr);
			System.out.println("Enter Student Id:");
			int std_id=Integer.parseInt(br.readLine());
			
			System.out.println("Enter New Student Name:");
			String std_name=br.readLine();
			
			System.out.println("Enter New Student Email:");
			String std_email=br.readLine();
			
			System.out.println("Enter New Student Branch:");
			String std_branch=br.readLine();
			
			System.out.println("Enter New Student age:");
			byte std_age=Byte.parseByte( br.readLine());
			
			System.out.println("Enter New Student Gender:");
			String std_gender= br.readLine();
			
			
			String qry1="update new_student set std_name=?, "
					+ "std_email=?,"
					+ "std_brach=?, std_age=?, std_gender=? where std_id=?";
			PreparedStatement pst=con.prepareStatement(qry1);
			pst.setInt(6, std_id);
			pst.setString(1, std_name);
			pst.setString(2, std_email);
			pst.setString(3, std_branch);
			pst.setByte(4, std_age);
			pst.setString(5, std_gender);
			
			res=pst.executeUpdate();
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return res;
	}

	public static int delete() {
		int res=0;
		Connection con=Test2.mycon();
		try {
			InputStreamReader isr=new InputStreamReader(System.in);
			BufferedReader br=new BufferedReader(isr);
			System.out.println("Enter Student Id:");
			int std_id=Integer.parseInt(br.readLine());
			
			String qry1="delete from new_student where std_id=?";
			PreparedStatement pst=con.prepareStatement(qry1);
			pst.setInt(1, std_id);
			
			res=pst.executeUpdate();
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		return res;
	}
	public static void select() {
		Connection con=Test2.mycon();
		try {
			InputStreamReader isr=new InputStreamReader(System.in);
			BufferedReader br=new BufferedReader(isr);
			System.out.println("Enter Student Id:");
			int std_id=Integer.parseInt(br.readLine());
			
			String qry1="select * from new_student where std_id=?";
			PreparedStatement pst=con.prepareStatement(qry1);
			pst.setInt(1, std_id);
			
			ResultSet rs=pst.executeQuery();
			while(rs.next()) {
				System.out.println( rs.getInt("std_id"));
				System.out.println( rs.getString("std_name"));
				System.out.println( rs.getString("std_email"));
				System.out.println( rs.getString("std_branch"));
				System.out.println( rs.getInt("std_age"));
				System.out.println( rs.getString("std_gender"));
				
			}
			
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
	}
	
	public static void main(String[] args) {
		Connection con=Test2.mycon();
		System.out.println(con);
		Scanner sc=new Scanner(System.in);
		System.out.println("Click 1 to Insert");
		System.out.println("Click 2 to Update");
		System.out.println("Click 3 to Delete");
		System.out.println("Click 4 to Retrive");
	

		int op=sc.nextInt();
		switch(op){
		case 1:{
			int res=Test2.insert();
			System.out.println("Record Inserted Sucessfully: "+res);
			break;
		}
		case 2:{
			int res=Test2.update();
			System.out.println("Record Updated Successfully: "+res);
			break;
		}
		case 3:{
			int res=Test2.delete();
			System.out.println("Record Deleted Sucessfully: "+res);
			break;
		}
		case 4:{
			Test2.select();
			break;
		}
		default:{
			
		}
		}
		
	}

}
