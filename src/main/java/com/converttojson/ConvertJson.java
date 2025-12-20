package com.converttojson;


	import java.util.*;

	import com.fasterxml.jackson.core.JsonProcessingException;
	import com.fasterxml.jackson.databind.ObjectMapper;
	import com.fasterxml.jackson.databind.SerializationFeature;

	public class ConvertJson {
	   
		public void mapping() throws JsonProcessingException {
			
			Map<String,Integer > velocityConfiguration = new HashMap<>();
			velocityConfiguration.put("userDailyCount", 10);
			
			
			Map<String,Integer > amountConfiguration = new HashMap<>();
			amountConfiguration.put("userDailyLimit", 10000);
			amountConfiguration.put("userPerTxnLimit", 10000);

			Map<String,Object> authoriser = new LinkedHashMap<>();
			authoriser.put("amountConfiguration", amountConfiguration);
			authoriser.put("velocityConfiguration", velocityConfiguration);
			
			
			Map<String,Object> definedLimits = new LinkedHashMap<>();
			definedLimits.put("authoriser", authoriser);

			Map<String,Object> configs = new LinkedHashMap<>();
			configs.put("definedLimits", definedLimits);

			Map<String,Object> TPAT = new LinkedHashMap<>();
			TPAT.put("configs", configs);

			Map<String,Object> OAT = new LinkedHashMap<>();
			OAT.put("configs", configs);
			
			Map<String,Object> PLT = new LinkedHashMap<>();
			PLT.put("TPAT", TPAT);
			PLT.put("OAT", OAT);

			Map<String,Object> PYMT = new LinkedHashMap<>();
			PYMT.put("PLT", PLT);
			
			Map<String, Object> productsConfigs = new LinkedHashMap<>();
			productsConfigs.put("PYMT", PYMT);
			
			
			Map <String, Object> fullmap = new LinkedHashMap<>();
			fullmap.put("userCrn", "280006271");
			fullmap.put("corpCRN", "26341078");
			fullmap.put("productsConfigs", productsConfigs);
			fullmap.put("statusCode", 0);
			fullmap.put("message", "Success");
			
			ObjectMapper mapper = new ObjectMapper();
			mapper.enable(SerializationFeature.INDENT_OUTPUT);
			String jsonfile = mapper.writeValueAsString(fullmap);
			
			System.out.println(jsonfile);
			
			
			

			
		

		}

}

