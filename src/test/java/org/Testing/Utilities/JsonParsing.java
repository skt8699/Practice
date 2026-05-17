package org.Testing.Utilities;

import org.json.JSONArray;
import org.json.JSONObject;

import io.restassured.response.Response;

public class JsonParsing 
{
	public static String Jsonparse(String response, String KeyName)
	{
		JSONObject ob=new JSONObject(response);
		return ob.get(KeyName).toString();
	}

	public static void JsonparseAllkeys(String response, String KeyName)
	{
		JSONArray js=new JSONArray(response);
		int L=js.length();
		for(int i=0;i<L;i++)
		{
			JSONObject ob=js.getJSONObject(i);
			System.out.println(ob.get(KeyName));
		}
	}
	
	public static String jsonParseUsingJsonpath(Response res, String jsonPath)
	{
		return res.jsonPath().getString(jsonPath);
	}

	// added method
	public static String JsonparseNested(String response, String outerKey, String innerKey)
	{
		JSONObject ob = new JSONObject(response);
		return ob.getJSONObject(outerKey).get(innerKey).toString();
	}

	// added method
	public static String JsonparseUserDataField(String response, String fieldName)
	{
		JSONObject ob = new JSONObject(response);
		String userData = ob.getJSONObject("data").getString("userData");
		JSONObject userDataObj = new JSONObject(userData);
		return userDataObj.get(fieldName).toString();
	}
}