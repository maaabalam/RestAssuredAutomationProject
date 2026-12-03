package com.api.utility;

import com.aventstack.extentreports.Status;
import io.restassured.filter.Filter;
import io.restassured.filter.FilterContext;
import io.restassured.response.Response;
import io.restassured.specification.FilterableRequestSpecification;
import io.restassured.specification.FilterableResponseSpecification;

public class FilterManager implements Filter {

	public ExtentReportSetup extentReportSetup;

	public Response filter(FilterableRequestSpecification requestSpec, FilterableResponseSpecification responseSpec,
			FilterContext ctx) {
		extentReportSetup = new ExtentReportSetup();
		logRequest(requestSpec);
		Response response = ctx.next(requestSpec, responseSpec);
		logResponse(response);
		return response;
	}

	public void logRequest(FilterableRequestSpecification requestSpec) {
		extentReportSetup.getTest().log(Status.INFO, "Request Method: " + requestSpec.getMethod());
		extentReportSetup.getTest().log(Status.INFO, "Request URI: " + requestSpec.getURI());
		extentReportSetup.getTest().log(Status.INFO, "Request Headers: " + requestSpec.getHeaders());
		extentReportSetup.getTest().log(Status.INFO, "Request Body: " + requestSpec.getBody());

	}

	public void logResponse(Response response) {
		extentReportSetup.getTest().log(Status.INFO, "Response Status Code: " + response.getStatusCode());
		extentReportSetup.getTest().log(Status.INFO, "Response Headers: " + response.getHeaders());
		extentReportSetup.getTest().log(Status.INFO, "Response Body: " + response.getBody().asString());
	}
}
