/*package org.Testing.TestScripts;

import java.io.IOException;
import java.util.Properties;

import org.json.JSONObject;
import org.Testing.TestSteps.HTTPMethods;
import org.Testing.Utilities.CommonData;
import org.Testing.Utilities.Json;
import org.Testing.Utilities.LoadPropertiesFile;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class TC1_Login
{
	@Test
	public void testCase1() throws IOException
	{
		// Clear old values before login
		CommonData.tokenValue = "";
		CommonData.loginUserId = "";

		String bodyData = Json.loadJsonFile("../TailwndAPI_FW/src/test/java/org/Testing/Payloads/bodyData.json");
		Properties pr = LoadPropertiesFile.propertiesFile("../TailwndAPI_FW/URI.properties");

		HTTPMethods http = new HTTPMethods(pr);
		Response res = http.postMethod(bodyData, "Login_Student_URI");

		System.out.println("*********************TC1_Login*****************");
		System.out.println("status code is " + res.statusCode());
		System.out.println("response data is " + res.asString());

		String responseBody = res.asString().trim();

		// Stop if login API failed
		if (res.statusCode() != 200)
		{
			System.out.println("Login API failed.");
			System.out.println("Expected status code: 200");
			System.out.println("Actual status code: " + res.statusCode());
			System.out.println("Actual response: " + responseBody);
			return;
		}

		// Stop if response is not JSON
		if (!responseBody.startsWith("{"))
		{
			System.out.println("Response is not JSON.");
			System.out.println("Actual response: " + responseBody);
			return;
		}

		JSONObject obj = new JSONObject(responseBody);

		if (!obj.has("data"))
		{
			System.out.println("'data' object not found in response.");
			return;
		}

		JSONObject dataObj = obj.getJSONObject("data");

		if (!dataObj.has("token"))
		{
			System.out.println("Token key not found in response.");
			System.out.println("Actual response JSON: " + responseBody);
			return;
		}

		CommonData.tokenValue = dataObj.getString("token");

		if (dataObj.has("userData"))
		{
			String userDataString = dataObj.getString("userData");

			if (userDataString != null && !userDataString.trim().isEmpty())
			{
				JSONObject userObj = new JSONObject(userDataString);

				if (userObj.has("_id"))
				{
					CommonData.loginUserId = String.valueOf(userObj.get("_id"));
				}
			}
		}

		System.out.println("Token Value is: " + CommonData.tokenValue);
		System.out.println("Login User ID is: " + CommonData.loginUserId);
	}
}*/


package org.Testing.TestScripts;

import java.io.IOException;
import java.util.Properties;

import org.Testing.Utilities.JsonParsing;
import org.Testing.TestSteps.HTTPMethods;
import org.Testing.Utilities.Json;
import org.Testing.Utilities.JsonVariable;
import org.Testing.Utilities.LoadPropertiesFile;
import org.Testing.Utilities.RandomData;
import org.Testing.Utilities.JsonParsing;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class TC1_Login 
{
	static String responseidValue;

	@Test
	public void testCase1() throws IOException 
	{
		String bodyData=Json.loadJsonFile("../TailwndAPI_FW/src/test/java/org/Testing/Payloads/bodyData.json");
		//System.out.println(bodyData);
		String randomId=RandomData.random();
		bodyData=JsonVariable.jsonvariablereplacement(bodyData, "id", randomId);
		
		Properties pr=LoadPropertiesFile.propertiesFile("../TailwndAPI_FW/URI.properties");
		HTTPMethods http=new HTTPMethods(pr);

		// use correct login key from properties
		Response res=http.postMethod(bodyData, "Login_Student_URI");

		System.out.println("*********************TC1*****************");
		System.out.println("status code is "+res.statusCode());
		System.out.println("response data is "+res.asString());

		// stop parsing if API failed
		if(res.statusCode()!=200)
		{
			System.out.println("Login API failed.");
			System.out.println("Expected status code: 200");
			System.out.println("Actual status code: "+res.statusCode());
			System.out.println("Actual response: "+res.asString());
			return;
		}

		// parse only when response is JSON
		if(res.asString().trim().startsWith("{"))
		{
			responseidValue=JsonParsing.Jsonparse(res.asString(), "id");
			System.out.println("response id is "+responseidValue);
		}
		else
		{
			System.out.println("Response is not JSON, so id cannot be parsed.");
		}
	}
}