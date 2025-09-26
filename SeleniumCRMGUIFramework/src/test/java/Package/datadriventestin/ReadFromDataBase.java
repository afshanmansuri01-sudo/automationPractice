package Package.datadriventestin;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class ReadFromDataBase {

	public static void main(String[] args) throws SQLException  {
		
		
	//step1:  MySQL JDBC driver ka object banaya (class: com.mysql.cj.jdbc.Driver).	
	Driver  d = new Driver();
	
	
	//step2: Is driver ko DriverManager ke paas register kiya, taa ki
	//DriverManager ko pata ho kaunsa driver use karna hai jab aap connection maangoge.
	DriverManager.registerDriver(d);
	
	
	
	Connection con = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3307/ninza_hrm", "root@%", "root");
	Statement st = con.createStatement();
	ResultSet result = st.executeQuery("select * from Project;");
	while (result.next()) {
		System.out.println(result.getString(1)+" " + result.getString(2));
	}
		con.close();
		
	
	
	
	}
	}
	
	
		
