package com.api.endpoints;

public class Routes {
	
	public static String base_url = "http://localhost:3000";
	
	public static String post_url = base_url+"/userDetails";
	
	public static String get_url = base_url+"/userDetails/{id}";
	
	public static String update_url = base_url+"/userDetails/{id}";
	
	public static String delete_url = base_url+"/userDetails/{username}";
	
}