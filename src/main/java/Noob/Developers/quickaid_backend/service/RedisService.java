package Noob.Developers.quickaid_backend.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;


import java.util.Optional;
import java.util.concurrent.TimeUnit;

@Slf4j
@Component
public class RedisService {

//    @Autowired
//    private RedisTemplate redisTemplate;
//
//
//
//    // Hume Redis se get karna hai qur redis mein value save hoti in form
//    // of key and value so we will need key for access the
//    // value and here we're using here weather so yaha country humari key hogi
//
//
//    public <T> T get(String key, Class<T> entityClass){
//
//        try {
//
//            // hum yaha redis se key nikal rahe hai pahle
//            Object o = redisTemplate.opsForValue().get(key);
//
//            // delho hume chahiye weather response na ki object theek hai to hum yaha karenge object ko weather mein change
//            // Note : Object har object like student college sabka parent hota hai to hum o ko Weather mein
//            // convert kar sakte hai using Object Mapper
//
//            ObjectMapper mapper = new ObjectMapper();
//            return mapper.readValue(o.toString(), entityClass);
//
//            // esme dete hai ek string to humne o ko convert kiya string mein aur
//            // dusra entity class jisme convert karna hai hume yaha karna hai weather mein
//        }
//        catch(Exception e){
//            log.error("Exception", e);
//            return null;
//        }
//
//    }
//
//
//    public void set(String key, Object o, Long ttl ){
//
//        try {
//
//            // hum yaha redis se key nikal rahe hai pahle
//            redisTemplate.opsForValue().set(key, o.toString(), ttl, TimeUnit.SECONDS);
//
//        }
//        catch(Exception e){
//            log.error("Exception", e);
//        }

    //  }


    // Recommended by AI

    // Redis mein do chije karni hai ek get aur ek set

    // First we need create object of RedisTemplate


    private final RedisTemplate<String, String> redisTemplate;
    private final ObjectMapper objectMapper;

    @Autowired
    public RedisService(RedisTemplate<String, String> redisTemplate, ObjectMapper objectMapper) {
        this.redisTemplate = redisTemplate;
        this.objectMapper = objectMapper;
    }


    public <T> Optional<T> get(String key, Class<T> entityClass) {
        try {
            String json = redisTemplate.opsForValue().get(key);
            if (json == null) return Optional.empty();
            T value = objectMapper.readValue(json, entityClass);
            return Optional.ofNullable(value);
        } catch (Exception e) {
            log.error("Redis get failed for key={}", key, e);
            return Optional.empty();
        }
    }


    public boolean set(String key, Object value, Long ttlSeconds) {
        try {
            String json = objectMapper.writeValueAsString(value);
            if (ttlSeconds == null || ttlSeconds <= 0) {
                redisTemplate.opsForValue().set(key, json);
            } else {
                redisTemplate.opsForValue().set(key, json, ttlSeconds, TimeUnit.SECONDS);
            }
            return true;
        } catch (Exception e) {
            log.error("Redis set failed for key={}", key, e);
            return false;
        }
    }

    // convenience overload
    public boolean set(String key, Object value) {
        return set(key, value, null);
    }

    public boolean delete(String key) {
        try {
            return Boolean.TRUE.equals(redisTemplate.delete(key));
        } catch (Exception e) {
            log.error("Redis delete failed for key={}", key, e);
            return false;
        }
    }

}
