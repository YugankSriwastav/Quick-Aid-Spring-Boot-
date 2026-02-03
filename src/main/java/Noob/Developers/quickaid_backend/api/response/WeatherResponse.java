package Noob.Developers.quickaid_backend.api.response;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Data
@Component
public class WeatherResponse {

    @Autowired
    private Current current;

    @Getter
    @Setter
    @Component
    public static class Current {
        private int temperature;
        private int feelsLike;

        @JsonProperty("weather_descriptions") // exact JSON key ke saath match
        private List<String> weatherDescriptions;

        @JsonProperty("weather_icons")
        private List<String> weatherIcons;

        private int humidity;
        private int wind_speed;
        private int pressure;
    }
}
