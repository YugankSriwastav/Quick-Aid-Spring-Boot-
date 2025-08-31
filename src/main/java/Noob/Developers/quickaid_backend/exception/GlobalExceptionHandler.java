package Noob.Developers.quickaid_backend.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler  {

  // Entry Already Exits Handler

  // hum yaha ek list le rahe hai usme error ke massage time aur status update kar rahe hai

  @ExceptionHandler(EntryAlreadyCreated.class)
  public ResponseEntity<?> entryAlreadyExits(EntryAlreadyCreated alreadyCreated){
    Map<String, Object> error = new HashMap<>();
    error.put("REASON OF ERROR", alreadyCreated.getMessage());
    error.put("timestamp", LocalDateTime.now());
    error.put("status", HttpStatus.CONFLICT);   // .value kya hota hai pta karna hoga

    return ResponseEntity.status( HttpStatus.CONFLICT).body(error);

  }

    @ExceptionHandler(UserNotFound.class)
    public ResponseEntity<?> entryAlreadyExits(UserNotFound userNotFound){
        Map<String, Object> error = new HashMap<>();
        error.put("REASON OF ERROR", userNotFound.getMessage());
        error.put("timestamp", LocalDateTime.now());
        error.put("status", HttpStatus.CONFLICT);   // .value kya hota hai pta karna hoga

        return ResponseEntity.status( HttpStatus.CONFLICT).body(error);

    }


  // 2nd Exception Handler is Entry Not Found (404)
@ExceptionHandler(EntryNotFound.class)
  public ResponseEntity<?> entryNotFound(EntryNotFound entryNotFound){
    Map<String, Object> error = new HashMap<>();

    error.put("REASON OF ERROR", entryNotFound.getMessage());
    error.put("TimesTamp",LocalDateTime.now());
    error.put("Status", HttpStatus.CONFLICT);
    return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
  }

  @ExceptionHandler(ComplaintNotFound.class)
  public ResponseEntity<?> complaintNotFound(ComplaintNotFound complaintNotFound){
    Map<String, Object> error= new HashMap<>();
    error.put("REASON OF ERROR",complaintNotFound.getMessage());
    error.put("TIME OF ERROR",LocalDateTime.now());
    error.put("Status",HttpStatus.CONFLICT);
    return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
  }
 @ExceptionHandler(UserNotCreated.class)
  public ResponseEntity<?> userNotCreated(UserNotCreated userNotCreated){
   Map<String, Object> error= new HashMap<>();
   error.put("REASON OF ERROR",userNotCreated.getMessage());
   error.put("TIME OF ERROR",LocalDateTime.now());
   error.put("Status",HttpStatus.CONFLICT);
   return ResponseEntity.status(HttpStatus.CONFLICT).body(error);
 }
}
