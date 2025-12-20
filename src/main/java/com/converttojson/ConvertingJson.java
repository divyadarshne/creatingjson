package com.converttojson;

import java.io.File;
import java.io.IOException;
import java.util.*;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;

public class ConvertingJson {
   
	public void mapping() throws IOException {
		
		LinkedHashMap<String, Integer> velocityConfiguration = new LinkedHashMap<>();
		velocityConfiguration.put("userDailyCount", 10);
		
		
		LinkedHashMap<String, Integer> amountConfiguration = new LinkedHashMap<>();
		amountConfiguration.put("userDailyLimit", 10000);
		amountConfiguration.put("userPerTxnLimit", 10000);

		Map<String, LinkedHashMap<String,Integer>> authoriser = new LinkedHashMap<>();
		authoriser.put("amountConfiguration", amountConfiguration);
		authoriser.put("velocityConfiguration", velocityConfiguration);
		
		
		Map<String,Map<String,LinkedHashMap<String,Integer>>> definedLimits = new LinkedHashMap<>();
		definedLimits.put("authoriser", authoriser);

		Map<String, Map<String,Map<String,LinkedHashMap<String,Integer>>>>configs = new LinkedHashMap<>();
		configs.put("definedLimits", definedLimits);

		Map<String,Map<String, Map<String,Map<String,LinkedHashMap<String,Integer>>>>> TPAT = new LinkedHashMap<>();
		TPAT.put("configs", configs);

		Map<String,Map<String, Map<String,Map<String,LinkedHashMap<String,Integer>>>>> OAT = new LinkedHashMap<>();
		OAT.put("configs", configs);
		
		Map<String, Map<String,Map<String, Map<String,Map<String,LinkedHashMap<String,Integer>>>>>> PLT = new LinkedHashMap<>();
		PLT.put("TPAT", TPAT);
		PLT.put("OAT", OAT);

		Map<String, Map<String, Map<String,Map<String, Map<String,Map<String,LinkedHashMap<String,Integer>>>>>>> PYMT = new LinkedHashMap<>();
		PYMT.put("PLT", PLT);
		
		Map<String, Map<String, Map<String, Map<String,Map<String, Map<String,Map<String,LinkedHashMap<String,Integer>>>>>>>> productsConfigs = new LinkedHashMap<>();
		productsConfigs.put("PYMT", PYMT);
		
		
		Map <String, Object> fullmap = new LinkedHashMap<>();
		fullmap.put("userCrn", "280006271");
		fullmap.put("corpCRN", "26341078");
		fullmap.put("productsConfigs", productsConfigs);
		fullmap.put("statusCode", 0);
		fullmap.put("message", "Success");
		
//		for(Map.Entry<String, Object> files: fullmap.entrySet()) {
//			System.out.println(files.getKey()+ " "+files.getValue());
//		}
//		Map<Integer,String>map1=new HashMap<Integer,String>();
//		map1.put(1,"a");
//		map1.put(2,"b");
//		
		ObjectMapper mapper = new ObjectMapper();
		mapper.enable(SerializationFeature.INDENT_OUTPUT);
		
		File jsonfile = new File("src/main/java/com/converttojson/jsonout.json");
		
		mapper.writeValue(jsonfile, fullmap);
		
		
		

		
	

	}

}
