import org.json.JSONArray;
import org.json.JSONObject;

import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;

public class CountryReader {

    public static void main(String[] args) {
        try {
            // Load JSON file from project root
            File file = new File("countries.json");
            String jsonText = new String(Files.readAllBytes(file.toPath()));

            // Parse JSON
            JSONArray jsonArray = new JSONArray(jsonText);
            ArrayList<Country> countryList = new ArrayList<>();

            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);
                String name = obj.getString("name");
                String capital = obj.getString("capital");
                String currency = obj.getString("currency");

                Country country = new Country(name, capital, currency);
                countryList.add(country);
            }

            // Print all countries
            for (Country c : countryList) {
                System.out.println(c);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
