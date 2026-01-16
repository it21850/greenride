package gr.hua.greenride.api;

import gr.hua.greenride.external.WeatherClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/weather")
public class WeatherApiController {

    private final WeatherClient weatherClient;

    public WeatherApiController(WeatherClient weatherClient) {
        this.weatherClient = weatherClient;
    }

    @GetMapping("/{city}")
    public ResponseEntity<Map<String, Object>> getWeatherForCity(@PathVariable String city) {

        Double temp = weatherClient.fetchTemperatureCelsius(city);

        Map<String, Object> body = new HashMap<>();
        body.put("city", city);

        if (temp == null) {
            double mockTemp = 18.0;
            body.put("temperature", mockTemp);
            body.put("status", "mock");
            body.put("message", "Using mock weather data (no API key configured).");
            return ResponseEntity.ok(body);
        }

        body.put("temperature", temp);
        body.put("status", "ok");
        body.put("message", "Fetched from OpenWeather.");
        return ResponseEntity.ok(body);
    }
}
