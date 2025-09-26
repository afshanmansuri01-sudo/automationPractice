       package Package.datadriventestin;
        import java.sql.Connection;
		import java.sql.DriverManager;
		import java.sql.ResultSet;
		import java.sql.SQLException;
		import java.sql.Statement;

		import com.mysql.cj.jdbc.Driver;

		public class ReadDataFromDataBase2 {
		public static void main(String[] args) throws SQLException 
		{
			Connection con = null;
			
			
			try {Driver driver=new Driver();
			DriverManager.registerDriver(driver);
			 con = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3307/ninza_hrm", "root@%", "root");
			Statement stat = con.createStatement();
			ResultSet result = stat.executeQuery("select * from project;");
			while(result.next())
			{
				System.out.println(result.getString(1)+"  "+result.getString(2)+"    "+result.getString(3));
			}
			} catch (Exception e) {
				System.out.println("exception handled");
			}finally {
				con.close();
			}
		}
		

		
		
		
	}
		//practice 
	/*
	 * public class ReadDataFRomDataBase {
	 * 
	 * public static void main(String [] args) { Connection con = null; try { Driver
	 * d = new Driver(); DriverManager.registerDriver(d); Connection con
	 * =DriverManager.getConnection("jdbc:mysql://49.249.28.218.3307//ninza_hrm",
	 * "root@%", "root");
	 * 
	 * Statement st = con.createStatement(); ResultSet res =
	 * st.executeQuery("SELCT * From Project"); while(res.next()) {
	 * System.out.println(res.getString(1)+ "|" +res.getString(2));
	 * 
	 * 
	 * }
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * 
	 * } }
	 * 
	 * 
	 */