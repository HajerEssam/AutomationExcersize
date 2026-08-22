package utils;


import com.jayway.jsonpath.JsonPath;
import com.jayway.jsonpath.PathNotFoundException;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.testng.Assert;

import java.io.FileReader;
import java.io.IOException;


public class JsonFileManager {
    String jsonReader;
    String jsonFilePath;

    public JsonFileManager(String jsonFilePath) {
        this.jsonFilePath = jsonFilePath;
        try {
            JSONObject data = (JSONObject) new JSONParser().parse(new FileReader(jsonFilePath));
            jsonReader = data.toJSONString();
        } catch (IOException | ParseException e) {
            e.printStackTrace();
            Assert.fail(e.getMessage());
        }
    }

    public String getTestData(String jsonPath) {
        String testData = "";
        String FinaltestData = "";

        try {
            testData = JsonPath.read(jsonReader, jsonPath);
            String timestamp = TestDataContext.getTimestamp();

            if(jsonPath.endsWith(".email")){
                String[] parts = testData.split("@");
                FinaltestData = parts[0] + "_" + timestamp + "@" + parts[1];
            }
            else if(jsonPath.endsWith(".userName") || jsonPath.endsWith(".password")){
                FinaltestData = testData+ "_" + timestamp;
            }
            else{
                FinaltestData = testData;
            }

        } catch (PathNotFoundException e) {
            e.printStackTrace();
            Assert.fail("No results for json path: '" + jsonPath + "' in the json file: '" + this.jsonFilePath + "'");
        }
        return FinaltestData;
    }
}