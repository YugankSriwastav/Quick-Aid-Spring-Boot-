package Noob.Developers.quickaid_backend.service;

import org.springframework.stereotype.Service;

import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class TokenBlockListService {
    Set<String> blockedToken = ConcurrentHashMap.newKeySet();


    public void blocklistToken(String token) {
        blockedToken.add(token);
    }

    public boolean isBlacklisted(String token) {
        return blockedToken.contains(token);
    }


}
