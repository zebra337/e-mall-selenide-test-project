package by.emall.utils;

import by.emall.models.RegData;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.testng.annotations.DataProvider;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.List;

public class JsonReader {

    @DataProvider(name = "regData")
    public Object[][] getRegData() throws IOException {
        String filePath = "src/test/resources/test-data/regData.json";
        List<RegData> regDataList = readTestDataFromJson(filePath);
        Object[][] data = new Object[regDataList.size()][1];
        for (int i = 0; i < regDataList.size(); i++) {
            data[i][0] = regDataList.get(i);
        }
        return data;
    }

    private List<RegData> readTestDataFromJson(String filePath) throws IOException {
        ObjectMapper objectMapper = new ObjectMapper();
        File file = new File(filePath);
        try (FileInputStream fis = new FileInputStream(file)) {
            return objectMapper.readValue(fis, new TypeReference<List<RegData>>() {
            });
        }
    }
}