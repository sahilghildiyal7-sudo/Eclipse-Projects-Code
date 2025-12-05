import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class jdbcConnectivity {

	public static void main(String[] args) throws SQLException {
		// TODO Auto-generated method stub
		Connection connect=DriverManager.getConnection( "jdbc:mysql://localhost:3306/Qadbt\r\n"
				+ "");
		Statement state=connect.createStatement();
		ResultSet s=state.executeQuery("SELECT * FROM qadbt.employeeinfo");
		s.next();
		System.out.println(s.getString(0));
		s.next();
		System.out.println(s.getInt(1));
		s.next();
		System.out.println(s.getString(2));
		
		

	}

}
