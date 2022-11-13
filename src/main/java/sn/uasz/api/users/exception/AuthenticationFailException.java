package sn.uasz.api.users.exception;

public class AuthenticationFailException extends IllegalArgumentException{
 public AuthenticationFailException(String msg){
     super(msg);
 }
}
