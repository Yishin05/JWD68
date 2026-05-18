package Repository;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

import Model.PassportBean;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PassportRepository {
	
	  public static void main(String[] args) {
	    //insertPassport("PJ", "B005", "Myanamr", LocalDate.now(), LocalDate.now());
	    //updatePassport("C002", LocalDate.now() , 5);
	    //deletePassport(6);
	    //getAllPassport();
		  System.out.println(getAllPassport1());
	    
	    /*PassportBean obj = new PassportBean();
	    obj.setPassportType("PV");
	    obj.setPassportNumber("B003");
	    obj.setNationality("Myanamr");
	    obj.setIssueDate(LocalDate.now());
	    obj.setExpiryDate(LocalDate.now());*/
	    
	  }

	  public static int insertPassport(PassportBean obj) {
	    int i = 0;
	    
	    Connection con = DBConnection.getConnection();
	    String sql="insert into passport(passport_type,passport_number,nationality,issue_date,expiry_date) values(?,?,?,?,?)";
	    
	    try {
	      PreparedStatement ps = con.prepareStatement(sql);
	      ps.setString(1, obj.getPassportType());
	      ps.setString(2, obj.getPassportNumber());
	      ps.setString(3, obj.getNationality());
	      ps.setDate(4, Date.valueOf(obj.getIssueDate()));
	      ps.setDate(5, Date.valueOf(obj.getIssueDate()));
	      
	      i = ps.executeUpdate(); // run quary
	            
	    } catch (SQLException e) {
	      System.out.println("Insert error : "+e.getMessage());
	    }
	    return i;
	  }
	  
	  public static int updatePassport(String passportNumber, LocalDate issueDate, int id) {
	    int i=0;
	    
	    Connection con=DBConnection.getConnection();
	    String sql = "update passport set id=?, passport_number = ?, issue_date = ? where id=?;";
	    
	    try {
	      PreparedStatement ps = con.prepareStatement(sql);
	      ps.setString(1, passportNumber);
	      ps.setDate(2, Date.valueOf(issueDate));
	      ps.setInt(3, id);
	      
	      i = ps.executeUpdate();
	      
	    } catch (SQLException e) {
	      System.out.println("Update error : "+e.getMessage());
	    }
	    return i;
	  }
	  
	  public static int deletePassport(int id) {
	    int i=0;
	    
	    Connection con = DBConnection.getConnection();
	    String sql = "delete from passport where id = ?";
	    
	    try {
	      PreparedStatement ps = con.prepareStatement(sql);
	      ps.setInt(1, id);
	      
	      i = ps.executeUpdate();
	      
	    } catch (SQLException e) {
	      System.out.println("Delete Error : "+e.getMessage());
	    }
	    return i;
	  }
	  
	  public static void getAllPassport() {
	    
	    Connection con = DBConnection.getConnection();
	    String sql="SELECT * FROM passport";
	    
	    try {
	      PreparedStatement ps = con.prepareStatement(sql);
	      
	      ResultSet rs = ps.executeQuery();
	      
	      while(rs.next()) {
	        System.out.println("type : "+rs.getString("passport_type"));
	        System.out.println("number : "+rs.getString("passport_number"));
	        System.out.println("expiry date : "+rs.getDate("expiry_date"));
	      }
	    } catch (SQLException e) {
	      System.out.println("select error : "+ e.getMessage());
	    }
	  }
	  
	  public static List<PassportBean> getAllPassport1() {
	  
	    List<PassportBean> list = new ArrayList<PassportBean>();
	    
	    Connection con = DBConnection.getConnection();
	    String sql="SELECT * FROM passport";
	    
	    try {
	      PreparedStatement ps = con.prepareStatement(sql);
	      
	      ResultSet rs = ps.executeQuery();
	      
	      while(rs.next()) {
	    	  PassportBean obj=new PassportBean();
	    	  obj.setPassportType(rs.getString("passport_type"));
	    	  obj.setPassportNumber(rs.getString("passport_number"));
	    	  obj.setExpireDate(rs.getString("expire_date").tolocalDate());
	      }
	        System.out.println("type : "+rs.getString("passport_type"));
	        System.out.println("number : "+rs.getString("passport_number"));
	        System.out.println("expiry date : "+rs.getDate("expiry_date"));
	      }
	    } catch (SQLException e) {
	      System.out.println("select error : "+ e.getMessage());
	    }
	    return list;
	  }
	}