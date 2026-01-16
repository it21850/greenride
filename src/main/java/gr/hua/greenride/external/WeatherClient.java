package gr.hua.greenride.external;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Component
public class WeatherClient {

    private final RestTemplate restTemplate;
    private final String apiKey;

    public WeatherClient(RestTemplate restTemplate,
                         @Value("${weather.api-key:}") String apiKey) {
        this.restTemplate = restTemplate;
        this.apiKey = apiKey;
    }

    /**
     * @return temperature in Celsius or null if cannot fetch (no key / error)
     */
    public Double fetchTemperatureCelsius(String city) {
        // No key => skip external call
        if (apiKey == null || apiKey.isBlank() || apiKey.equals("PUT_YOUR_OPENWEATHER_KEY_HERE")) {
            return null;
        }

        try {
            String url =
                    "https://api.openweathermap.org/data/2.5/weather?q=" + city +
                            "&appid=" + apiKey +
                            "&units=metric";

            @SuppressWarnings("unchecked")
            Map<String, Object> res = restTemplate.getForObject(url, Map.class);
            if (res == null) return null;

            @SuppressWarnings("unchecked")
            Map<String, Object> main = (Map<String, Object>) res.get("main");
            if (main == null) return null;

            Object temp = main.get("temp");
            if (temp instanceof Number) return ((Number) temp).doubleValue();

            return null;
        } catch (Exception e) {
            return null;
        }
    }
}
