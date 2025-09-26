package Package.datadriventestin;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ReadDataFromJsonTest {

	public static void main(String[] args) throws FileNotFoundException, IOException, ParseException {
		// TODO Auto-generated method stub
        // i need to dd dependancy of JSONSimple
		
		//step1: Parse Json physical file into java object using json parse class
		
		
		JSONParser parser = new JSONParser();
		Object obj= parser.parse(new FileReader("C:\\Users\\DELL\\Desktop\\appcommonData.json"));
		
		
		//step 2 :converting java object into jason object using downcasting
		
		JSONObject map = (JSONObject)obj;
		
		
		
		 // step 3 : by using get() get the value of key
		System.out.println(map.get ("url"));
		
		//step4 : get all the remaining values 
		System.out.println(map.get("browser"));
		System.out.println(map.get("username"));
		System.out.println(map.get("password"));
		System.out.println(map.get("timeout"));
		
				
		
		
		
		
		
		
	}

}
