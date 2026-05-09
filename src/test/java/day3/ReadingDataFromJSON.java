package day3;

import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;

public class ReadingDataFromJSON {

	public static void main(String[] args) throws IOException, ParseException {
		// TODO Auto-generated method stub
		FileReader reader = new FileReader("./src\\test\\resources\\commondata.json");
		JSONParser ref = new JSONParser();
		Object javaObj = ref.parse(reader);
		JSONObject jsonObj = (JSONObject) javaObj;
		String browser = jsonObj.get("browser").toString();
		String url = jsonObj.get("url").toString();
		String username = jsonObj.get("username").toString();
		String password = jsonObj.get("password").toString();
		System.out.println("Browser:"+browser);
		System.out.println("URL:"+url);
		System.out.println("Username:"+username);
		System.out.println("Password:"+password);

	}

}
