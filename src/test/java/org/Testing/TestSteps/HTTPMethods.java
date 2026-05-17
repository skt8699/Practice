package org.Testing.TestSteps;

import static io.restassured.RestAssured.given;

import java.util.Properties;

import io.restassured.http.ContentType;
import io.restassured.response.Response;

public class HTTPMethods
{
	Properties pr;

	public HTTPMethods(Properties pr)
	{
		this.pr = pr;
	}

	public Response postMethod(String bodyData, String uriKey)
	{
		return given()
				.contentType(ContentType.JSON)
				.body(bodyData)
				.when()
				.post(pr.getProperty(uriKey));
	}

	public Response postMethodWithTokenAndFormData(String bodyData, String uriKey, String token)
	{
		return given()
				.header("Authorization", "Bearer " + token)
				.multiPart("studentData", bodyData, "text/plain")
				.when()
				.post(pr.getProperty(uriKey));
	}

	public Response updateRecordsWithTokenAndFormData(String bodyData, String uriKey, String token)
	{
		return given()
				.header("Authorization", "Bearer " + token)
				.multiPart("studentData", bodyData, "text/plain")
				.when()
				.put(pr.getProperty(uriKey));
	}

	public Response postTeacherMethodWithTokenAndFormData(String bodyData, String uriKey, String token, String schoolId)
	{
		return given()
				.header("Authorization", "Bearer " + token)
				.queryParam("schoolId", schoolId)
				.multiPart("teacherData", bodyData, "text/plain")
				.when()
				.post(pr.getProperty(uriKey));
	}

	public Response updateTeacherWithTokenAndFormData(String bodyData, String uriKey, String token, String teacherId, String schoolId)
	{
		return given()
				.header("Authorization", "Bearer " + token)
				.queryParam("_id", teacherId)
				.queryParam("schoolId", schoolId)
				.multiPart("teacherData", bodyData, "text/plain")
				.when()
				.put(pr.getProperty(uriKey));
	}

	public Response postManagementUserMethodWithTokenAndFormData(String bodyData, String uriKey, String token, String schoolId)
	{
		return given()
				.header("Authorization", "Bearer " + token)
				.queryParam("schoolId", schoolId)
				.multiPart("managementUserData", bodyData, "text/plain")
				.when()
				.post(pr.getProperty(uriKey));
	}

	public Response updateManagementUserWithTokenAndFormData(String bodyData, String uriKey, String token, String managementUserId, String schoolId)
	{
		return given()
				.header("Authorization", "Bearer " + token)
				.queryParam("_id", managementUserId)
				.queryParam("schoolId", schoolId)
				.multiPart("managementUserData", bodyData, "text/plain")
				.when()
				.put(pr.getProperty(uriKey));
	}

	public Response postOperationTeamMethodWithTokenAndFormData(String bodyData, String uriKey, String token)
	{
		return given()
				.header("Authorization", "Bearer " + token)
				.multiPart("teacherData", bodyData, "text/plain")
				.when()
				.post(pr.getProperty(uriKey));
	}
}