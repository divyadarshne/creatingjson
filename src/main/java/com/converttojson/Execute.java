package com.converttojson;

import com.fasterxml.jackson.core.JsonProcessingException;

public class Execute {

	public static void main(String[] args) {
		ConvertingJson convertingJson = new ConvertingJson();
		try {
			convertingJson.mapping();
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
