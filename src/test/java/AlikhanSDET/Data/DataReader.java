package AlikhanSDET.Data;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
// ...existing code... (removed unused import)

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataReader {
	// This class can be used to read data from external sources like Excel, CSV, or
	// JSON files.
	public List<HashMap<String, String>> getJsonDataToMap( ) throws IOException {
	 //read json to string
				String jsonContent = FileUtils.readFileToString(
					new File(System.getProperty("user.dir") + "/seleniumFramewrokDesign/src/test/java/AlikhanSDET/Data/PurchaseOrder.json"),
					StandardCharsets.UTF_8);
	
	//String to HashMap - use Jackson Databind
	 ObjectMapper mapper = new ObjectMapper();
	 List<HashMap<String, String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>(){});
	 return data;
 }

}
