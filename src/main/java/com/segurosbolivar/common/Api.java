package com.segurosbolivar.common;

import java.util.function.Function;
import java.util.stream.Stream;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class Api {
  public static <T> ResponseEntity<T> ok(T resp) {

    return ResponseEntity.status(HttpStatus.OK).body(resp);
  }
  public static <T> ResponseEntity<T> badRequest() {
    return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(null);
  }
}
