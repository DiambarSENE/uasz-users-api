package sn.uasz.api.users.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class ExceptionControllerAdvice {
     @ExceptionHandler(value = AuthenticationFailException.class)
     public  final ResponseEntity<String> handleAuthenticationFailException(AuthenticationFailException exception){
          return  new ResponseEntity<>(exception.getMessage(), HttpStatus.BAD_REQUEST);
     }
     @ExceptionHandler(value = UserNotExistsException.class)
     public  final ResponseEntity<String> handleUserFailException(UserNotExistsException exception){
          return  new ResponseEntity<>(exception.getMessage(), HttpStatus.BAD_REQUEST);
     }
     @ExceptionHandler(value = ImpossibleAjouterProduit.class)
     public  final ResponseEntity<String> handleUserFailException(ImpossibleAjouterProduit exception){
          return  new ResponseEntity<>(exception.getMessage(), HttpStatus.BAD_REQUEST);
     }

}
