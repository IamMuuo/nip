package com.github.iammuuo.nip.url.service;

import org.springframework.stereotype.Service;

import com.github.iammuuo.nip.url.dto.CreateShortUrlRequest;
import com.github.iammuuo.nip.url.dto.ShortUrlResponse;
import com.github.iammuuo.nip.url.entity.ShortUrl;
import com.github.iammuuo.nip.url.repository.ShortUrlRepository;

@Service
public class ShortUrlService {

  private final ShortUrlRepository shortUrlRepository;
  private final ShortUrlGenerator shortUrlGenerator;

  ShortUrlService(ShortUrlRepository shortUrlRepository, ShortUrlGenerator shortUrlGenerator) {
    this.shortUrlRepository = shortUrlRepository;
    this.shortUrlGenerator = shortUrlGenerator;
  }

  public ShortUrlResponse createShortUrl(CreateShortUrlRequest createShortUrlRequest) {
    final String key = generateUniqueShortUrl();

    final ShortUrl shortUrl = ShortUrl.builder()
        .shortKey(key)
        .redirectType(createShortUrlRequest.redirectType())
        .longUrl(createShortUrlRequest.longUrl())
        .expiresAt(createShortUrlRequest.expiresAt())
        .build();

    final ShortUrl created = shortUrlRepository.saveAndFlush(shortUrl);
    return toResponse(created);
  }

  /*
   * generateUniqueShortUrl
   *
   * Generates random short urls keys wrapping the shortUrlGenerator
   * also effectively checking for collissions
   */
  private String generateUniqueShortUrl() {
    String key;
    do {
      key = shortUrlGenerator.generate();

    } while (shortUrlRepository.existsByShortKey(key));
    return key;

  }

  private ShortUrlResponse toResponse(ShortUrl shortUrl) {
    return ShortUrlResponse.builder()
        .shortKey(shortUrl.getShortKey())
        .longUrl(shortUrl.getLongUrl())
        .redirectType(shortUrl.getRedirectType())
        .expiresAt(shortUrl.getExpiresAt())
        .createdAt(shortUrl.getCreatedAt())
        .updatedAt(shortUrl.getUpdatedAt())
        .build();
  }
}
