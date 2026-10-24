package com.api.functionalities;

import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;

import com.api.base.BaseServiceConfig;
import com.api.models.request.ProductAddRequest;

import io.restassured.response.Response;

public class Products extends BaseServiceConfig{
	public static final String BASE_PATH = "/products/";
	
	public Response addProducts(ProductAddRequest payload) {
		return postrequest(payload, BASE_PATH + "add");
	}
	
	public Response getProducts(String resource) {
		return getrequest(BASE_PATH + resource);
	}

	public Response getAllProducts() {
		return getrequest(BASE_PATH);
	}

	public Response searchProducts(String searchTerm) {
		String encodedSearchTerm = URLEncoder.encode(searchTerm, StandardCharsets.UTF_8);
		return getrequest(BASE_PATH + "search?q=" + encodedSearchTerm);
	}

	public Response getCategories() {
		return getrequest(BASE_PATH + "category-list");
	}

	public Response getProductsByCategory(String category) {
		return getrequest(BASE_PATH + "category/" + category);
	}

	public Response getProduct(String id) {
		return getrequest(BASE_PATH + id);
	}
}
