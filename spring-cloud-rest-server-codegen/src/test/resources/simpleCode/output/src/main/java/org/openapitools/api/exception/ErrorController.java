package org.openapitools.api.exception;

import fr.lcdp.rest.provide.pharmaide.dto.RestError;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import javax.servlet.http.HttpServletRequest;

@ControllerAdvice
public class ErrorController {

    @ExceptionHandler(RestException.class)
    public ResponseEntity<?> handleError(HttpServletRequest req, RestException ex)
    {
        return new ResponseEntity(ex.getRestError(), ex.getStatus());
    }
}
