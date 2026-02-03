package Noob.Developers.quickaid_backend.configuration;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.StringRedisSerializer;

@Configuration
public class RedisConfiguration {
//
//    // Note hum yah configuration calss yah likhe hai taki hum apne wsl cli redis se
//    // spring boot ke redis ka connection build kar yani hum jo spring boot se redis mein save
//    // kare wah wsl cli se bhi wah changes dekh sake and vice versa
//    @Bean
//    public RedisTemplate redisTemplate(RedisConnectionFactory redisConnectionFactory){
//
//        // >> RedisConnection factory ek interface hai jo redis ke sath connection
//        // banane mein use hota hai
//
//        RedisTemplate redisTemplate = new RedisTemplate<>();
//        redisTemplate.setConnectionFactory(redisConnectionFactory);
//        redisTemplate.setKeySerializer(new StringRedisSerializer());
//        redisTemplate.setValueSerializer(new StringRedisSerializer());
//        return redisTemplate;
//    }


    // Recommended by AI

    @Bean
    public RedisTemplate<String, String> redisTemplate(
                           RedisConnectionFactory redisConnectionFactory)
    {

        RedisTemplate<String, String> template = new RedisTemplate<>();

        template.setConnectionFactory(redisConnectionFactory);

        StringRedisSerializer serializer = new StringRedisSerializer();

        // yaha serializer ka use hai string to byte aur byte to string convert kare,
        // kyu RedisTemplate kewal Byte samjhta hai na ki String



        template.setKeySerializer(serializer);
        template.setValueSerializer(serializer);
        template.setHashKeySerializer(serializer);
        template.setHashValueSerializer(serializer);

        template.afterPropertiesSet();

        return template;


    }
}
