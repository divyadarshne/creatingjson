package com.converttojson;

import java.io.IOException;

import com.fasterxml.jackson.core.JsonProcessingException;

public class Execute {

	public static void main(String[] args) throws IOException {
		//ConvertingJson convertingJson = new ConvertingJson();
		ConvertJson convertJson = new ConvertJson();
		try {

			convertJson.mapping();
		} catch (JsonProcessingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}
