package Noob.Developers.quickaid_backend.service;

import Noob.Developers.quickaid_backend.api.response.WeatherResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

@Slf4j
@Component
public class WeatherService {

    private static final String apiKey = "xxxxxxxxxxxxxx";
    private static final String API = "http://api.weatherstack.com/current?access_key=API_KEY&query=CITY";

    // RestTemplate is a class that process http request for us and that give us response
    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private RedisService redisService;

    public Optional<WeatherResponse> getWeather (String city){

        Optional<WeatherResponse> weatherResponse = redisService.get("weather_of_"+ city, WeatherResponse.class);

        // >> hum yaha key diye city aur Weather.class diye ki WeatherResponse mein convert hona hai

        //
        if(weatherResponse.isPresent()){
            return weatherResponse;
        }else{
            String finalApi = API.replace("CITY",city).replace("API_KEY", apiKey);
            ResponseEntity<WeatherResponse> response = restTemplate.exchange(finalApi, HttpMethod.GET , null , WeatherResponse.class);
            WeatherResponse body = response.getBody();

            System.out.println("ROW JSON:/n"+ body );
            log.info("weather response {}", body);

            //

            if(body != null){
                redisService.set("weather_of_" + city, body, 300L);
            }
            return Optional.ofNullable(body);
        }



    }


    public ResponseEntity<String> getWeatherRaw(String city) {
        // Replace CITY and API_KEY in URL
        String finalApi = API.replace("CITY", city).replace("API_KEY", apiKey);

        // Make GET request
        ResponseEntity<String> response = restTemplate.exchange(finalApi, HttpMethod.GET, null, String.class);

        // Print raw JSON
        System.out.println("RAW JSON:\n" + response.getBody());

        // Return the whole ResponseEntity
        return response;
    }

}
