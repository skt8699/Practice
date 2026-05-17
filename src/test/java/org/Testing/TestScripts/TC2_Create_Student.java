package org.Testing.TestScripts;

import java.io.IOException;
import java.util.Properties;

import org.json.JSONArray;
import org.json.JSONObject;
import org.Testing.TestSteps.HTTPMethods;
import org.Testing.Utilities.CommonData;
import org.Testing.Utilities.Json;
import org.Testing.Utilities.LoadPropertiesFile;
import org.Testing.Utilities.RandomData;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.response.Response;

public class TC2_Create_Student
{
	@Test
	public void testCase2() throws IOException
	{
		// Call login only once if token is empty
		if (CommonData.tokenValue == null || CommonData.tokenValue.trim().isEmpty())
		{
			new TC1_Login().testCase1();
		}

		// If login still failed, stop here
		if (CommonData.tokenValue == null || CommonData.tokenValue.trim().isEmpty())
		{
			System.out.println("Create Student skipped because login token is empty.");
			return;
		}

		String bodyData = Json.loadJsonFile("../TailwndAPI_FW/src/test/java/org/Testing/Payloads/bodyData1.json");
		String randomId = RandomData.random().replace("-", "").replaceAll("[^0-9]", "");

		if (randomId.length() < 8)
		{
			randomId = randomId + "12345678";
		}

		JSONObject json = new JSONObject(bodyData);
		json.put("admissionNumber", "2024" + randomId.substring(0, 6));
		json.put("userName", "student" + randomId.substring(0, 6));

		if (json.has("email"))
		{
			json.put("email", "student" + randomId.substring(0, 6) + "@gmail.com");
		}

		if (json.has("parentsData"))
		{
			JSONArray parentsArray = json.getJSONArray("parentsData");

			if (parentsArray.length() > 0)
			{
				JSONObject parentObj = parentsArray.getJSONObject(0);
				parentObj.put("parentEmail", "parent" + randomId.substring(0, 6) + "@gmail.com");
				parentObj.put("parentMobileNumber", "98" + randomId.substring(0, 8));
			}
		}

		bodyData = json.toString();

		Properties pr = LoadPropertiesFile.propertiesFile("../TailwndAPI_FW/URI.properties");
		HTTPMethods http = new HTTPMethods(pr);

		Response res = http.postMethodWithTokenAndFormData(bodyData, "Create_Student_URI", CommonData.tokenValue);

		System.out.println("*********************TC2_Create_Student*****************");
		System.out.println("status code is " + res.statusCode());
		System.out.println("response data is " + res.asString());

		Assert.assertEquals(res.statusCode(), 200, "Create Student API failed");

		try
		{
			CommonData.studentId = res.jsonPath().getString("data._id");
			System.out.println("Created Student Id is " + CommonData.studentId);
		}
		catch (Exception e)
		{
			System.out.println("Student id not found in create response.");
		}
	}
}