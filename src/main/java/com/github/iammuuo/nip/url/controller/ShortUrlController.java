package com.github.iammuuo.nip.url.controller;

import java.net.URI;
import java.time.Instant;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.github.iammuuo.nip.url.dto.CreateShortUrlRequest;
import com.github.iammuuo.nip.url.dto.ShortUrlResponse;
import com.github.iammuuo.nip.url.entity.RedirectType;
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
  public ResponseEntity<?> hello(@PathVariable String shortCode) {
    final ShortUrlResponse shortUrlResponse = shortUrlService.getUrlByShortCode(shortCode);
    if (shortUrlResponse.expiresAt() != null && shortUrlResponse.expiresAt().isBefore(Instant.now())) {
      return ResponseEntity.notFound().build();
    }
    if (shortUrlResponse.redirectType() == RedirectType.TEMPORARY) {
      return ResponseEntity
          .status(HttpStatus.FOUND)
          .location(URI.create(shortUrlResponse.longUrl()))
          .build();
    }
    return ResponseEntity
        .status(HttpStatus.PERMANENT_REDIRECT)
        .location(URI.create(shortUrlResponse.longUrl()))
        .build();
  }

  @PostMapping("/api/short-url")
  public ResponseEntity<?> createShortUrl(@RequestBody CreateShortUrlRequest createShortUrlRequest) {
    var created = shortUrlService.createShortUrl(createShortUrlRequest);
    return ResponseEntity.status(HttpStatus.CREATED).body(created);

  }

}
