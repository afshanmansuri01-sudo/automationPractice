package Package.datadriventestin;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

import com.mysql.cj.jdbc.Driver;

public class InsertDataInsideDatabase2 {
	public static void main(String []agrs) throws SQLException {
		
   
		Driver driver=new Driver();
		DriverManager.registerDriver(driver);
		//database addresss
		Connection con = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3307/ninza_hrm", "root@%", "root");
		//
		Statement stat = con.createStatement();
        int res = stat.executeUpdate(
            "INSERT INTO project VALUES('NH_PROJ_077','MeeMumbaikar','29/08/2025','JAA5','Running','0');"
        );

        System.out.println("Rows affected: " + res);}} //correct n simple code

    /*} catch (SQLException e) {
        // Handles SQL-related errors
        e.printStackTrace();
    } finally {
        // Step 5: Close resources
        try {
            if (stat != null) {
                stat.close();
            }
            if (conn != null) {
                conn.close();
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }}}}
*/
		
		

	


	/*
	 * public static void main(String[] args) throws SQLException { // TODO
	 * Auto-generated method stub Driver driverref = new Driver();
	 * DriverManager.registerDriver(driverref); Connection conn =
	 * DriverManager.getConnection("jdbc:mysql://49.249.28.218:8091/ninza_hrm",
	 * "rmgyanta","rmgy@9999"); Statement stat= conn.createStatement(); int res =
	 * stat.
	 * executeUpdate("insert into project values('NH_PROJ_077','MeeMumbaikar','29/08/2025','JAA5','Running','7');"
	 * ); System.out.println(res);
	 * 
	 * conn.close();
	 */