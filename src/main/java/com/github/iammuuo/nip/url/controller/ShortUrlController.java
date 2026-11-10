package com.github.iammuuo.nip.url.controller;

import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.iammuuo.nip.url.dto.CreateShortUrlRequest;
import com.github.iammuuo.nip.url.service.ShortUrlService;

import jakarta.annotation.security.PermitAll;

@RestController
@RequestMapping("/")
public class ShortUrlController {
  private ShortUrlService shortUrlService;

  ShortUrlController(ShortUrlService shortUrlService) {
    this.shortUrlService = shortUrlService;

  }

  @PermitAll
  @GetMapping("/{shortCode}")
  public ResponseEntity<?> hello() {
    return ResponseEntity.ok().body("Hello from Java");
  }

  @PostMapping("/api/short-url")
  public ResponseEntity<?> createShortUrl(@RequestBody CreateShortUrlRequest createShortUrlRequest) {
    var created = shortUrlService.createShortUrl(createShortUrlRequest);
    return ResponseEntity.status(HttpStatus.CREATED).body(created);

  }

  private UUID currentAccountId() {
    String principal = org.springframework.security.core.context.SecurityContextHolder
        .getContext().getAuthentication().getName();
    return UUID.fromString(principal);
  }

}
