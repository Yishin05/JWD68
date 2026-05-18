package Repository;
import Config.DBConnection;
import Model.StudentBean;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Student_Repository {
	
	public int saveStudent(StudentBean student) throws SQLException {
	        String sql = "INSERT INTO student(name, email) VALUES(?, ?)";
	        
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
	            ps.setString(1, student.getName());
	            ps.setString(2, student.getEmail());
	            ps.executeUpdate();
	            ResultSet rs = ps.getGeneratedKeys();
	            return rs.next() ? rs.getInt(1) : 0;
	        }
	    }

	    public List<StudentBean> getAllStudents() throws SQLException {
	        List<StudentBean> list = new ArrayList<>();
	        String sql = "SELECT * FROM student";
	        try (Connection conn = DBConnection.getConnection();
	             Statement st = conn.createStatement();
	             ResultSet rs = st.executeQuery(sql)) {
	            while (rs.next()) {
	                StudentBean s = new StudentBean();
	                s.setId(rs.getInt("id"));
	                s.setName(rs.getString("name"));
	                s.setEmail(rs.getString("email"));
	                list.add(s);
	            }
	        }
	        return list;
	    }
	}


