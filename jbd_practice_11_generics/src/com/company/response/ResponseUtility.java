package com.company.response;

public class ResponseUtility {

	public <T> ApiResponse<T> success(T data) {

		return new ApiResponse<>(true, "Request successful", data);

	}
	
	public <T> ApiResponse<T> failure(String  message) {

		return new ApiResponse<>(false, message, null);

	}
}
