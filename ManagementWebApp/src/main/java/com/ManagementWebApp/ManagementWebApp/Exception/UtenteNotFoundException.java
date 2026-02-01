package com.ManagementWebApp.ManagementWebApp.Exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.NOT_FOUND, reason="No Utente Found")
public class UtenteNotFoundException extends RuntimeException {
    public UtenteNotFoundException() {
        super();
      }
    
      public UtenteNotFoundException(String message, Throwable cause) {
        super(message, cause);
      }
    
      public UtenteNotFoundException(String message) {
        super(message);
      }
    
      public UtenteNotFoundException(Throwable cause) {
        super(cause);
      }
    
}
