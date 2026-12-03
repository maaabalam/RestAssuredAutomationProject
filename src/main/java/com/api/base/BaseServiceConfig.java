package com.api.base;

import org.apache.http.params.CoreConnectionPNames;

import com.api.utility.FilterManager;

import io.restassured.RestAssured;
import io.restassured.config.HttpClientConfig;
import io.restassured.config.RestAssuredConfig;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

@SuppressWarnings("deprecation")
public class BaseServiceConfig {
	
	private static final String BASE_URL = "https://dummyjson.com/";
	private RequestSpecification requestSpecification;
	
	static {
		 RestAssured.config = RestAssuredConfig.config().httpClient(
		            HttpClientConfig.httpClientConfig()
		                .reuseHttpClientInstance()
		                .setParam(CoreConnectionPNames.CONNECTION_TIMEOUT, 5000)
		                .setParam(CoreConnectionPNames.SO_TIMEOUT, 5000)
		        );
		RestAssured.filters(new FilterManager());
	}
	
	public BaseServiceConfig() {
		requestSpecification = RestAssured.given().baseUri(BASE_URL);
	}
	
	public Response postrequest(Object payload, String resource) {
		return requestSpecification.contentType(ContentType.JSON).body(payload).post(resource);
	}
	
	public void setTokenInHeader(String token) {
		requestSpecification.header("Authorization", "Bearer " +token);
	}
	
	public Response getrequest(String resource) {
		return requestSpecification.get(resource);
	}
}
