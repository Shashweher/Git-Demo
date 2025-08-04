package rahulshettyacademy.data;

import java.io.File;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils; // ✅ Required import

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataReader {
    public List<HashMap<String, String>> getJsonDataToMap() throws Exception {
        // Read JSON to stringS
        String jsonContent = FileUtils.readFileToString(
            new File(System.getProperty("user.dir") + "\\src\\test\\java\\rahulshettyacademy\\data\\PurchaseOrder.json"),
            StandardCharsets.UTF_8
        );

        // Convert JSON string to List of HashMaps
        ObjectMapper mapper = new ObjectMapper();
        return mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {});
    }
}
