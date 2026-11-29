
package com.github.iammuuo.nip.url.service;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.NOT_FOUND)

class ShortCodeNotFoundException extends RuntimeException {
  public ShortCodeNotFoundException(String key) {
    super("ShortCode with key " + key + " was not found");
  }

}
