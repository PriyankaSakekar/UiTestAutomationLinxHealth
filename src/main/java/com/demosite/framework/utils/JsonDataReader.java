package com.demosite.framework.utils;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.core.type.TypeReference;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;
public class JsonDataReader {

    public static Object[][] readJsonData(String filePath)
        throws IOException {

    ObjectMapper mapper = new ObjectMapper();

    List<Map<String, String>> testData =
            mapper.readValue(
                    new File(filePath),
                    new TypeReference<
                            List<Map<String, String>>>() {}
            );

    Object[][] data = new Object[testData.size()][1];

    for (int i = 0; i < testData.size(); i++) {
        data[i][0] = testData.get(i);
    }

    return data;
}
}