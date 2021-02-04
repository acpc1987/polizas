package com.segurosbolivar.common;

import java.util.NoSuchElementException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;


import com.segurosbolivar.profile.services.PolizasService;

@ControllerAdvice
public class ExceptionHandler extends ResponseEntityExceptionHandler {

  static final Logger logg = LoggerFactory.getLogger(ProfileService.class);

  @org.springframework.web.bind.annotation.ExceptionHandler({
    NullPointerException.class,
    IllegalArgumentException.class,
    IllegalStateException.class
  })
  public ResponseEntity<Object> handleMethodInternalError(Exception ex, WebRequest request) {

    APIResponse errors = new APIResponse();
    String message = "Se presento un error GRAVE no controlado";
    errors.setMessages(message);
    errors.setStatus(String.valueOf(ConstantesShoppingCar.ERROR_RESPONSE));
    ErrorResponse errorReponse = new ErrorResponse();
    errorReponse.setType("InternalError");
    errors.setError(errorReponse);
    logger.error(message, ex);

    return handleExceptionInternal(
        ex, errors, new HttpHeaders(), HttpStatus.INTERNAL_SERVER_ERROR, request);
  }
  
  
  @org.springframework.web.bind.annotation.ExceptionHandler(NoSuchElementException.class)
  public ResponseEntity<Object> handleMethodNoDataFound(Exception ex, WebRequest request) {

    APIResponse errors = new APIResponse();
    String message ="No ha encontrado datos en la consulta: [" + ex.getMessage() + "]";
    errors.setMessages(message);
    errors.setStatus(String.valueOf(HttpStatus.NOT_FOUND.value()));
    ErrorResponse errorReponse = new ErrorResponse();
    errorReponse.setType("No data found");
    errors.setError(errorReponse);
    logger.error(message, ex);

    return handleExceptionInternal(
        ex, errors, new HttpHeaders(), HttpStatus.INTERNAL_SERVER_ERROR, request);
  }
  
}
