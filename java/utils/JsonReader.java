package utils;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.io.FileReader;

public class JsonReader {

    static JsonObject data;

    static {

        try {

            FileReader reader =
                    new FileReader("src/test/resources/TestData/loginData.json");

            data = JsonParser.parseReader(reader).getAsJsonObject();

        } catch (Exception e) {

            throw new RuntimeException(e);
        }
    }

    public static String getData(String key) {

        return data.get(key).getAsString();
    }
}