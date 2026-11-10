package com.github.iammuuo.nip.url.service;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.github.iammuuo.nip.account.entity.Account;
import com.github.iammuuo.nip.account.repository.AccountRepository;
import com.github.iammuuo.nip.account.service.exceptions.AccountNotFoundException;
import com.github.iammuuo.nip.url.dto.CreateShortUrlRequest;
import com.github.iammuuo.nip.url.dto.ShortUrlResponse;
import com.github.iammuuo.nip.url.entity.ShortUrl;
import com.github.iammuuo.nip.url.repository.ShortUrlRepository;

@Service
public class ShortUrlService {

  private final ShortUrlRepository shortUrlRepository;
  private final ShortUrlGenerator shortUrlGenerator;
  private final AccountRepository accountRepository;

  ShortUrlService(ShortUrlRepository shortUrlRepository, ShortUrlGenerator shortUrlGenerator,
      AccountRepository accountRepository) {
    this.shortUrlRepository = shortUrlRepository;
    this.shortUrlGenerator = shortUrlGenerator;
    this.accountRepository = accountRepository;
  }

  public ShortUrlResponse createShortUrl(CreateShortUrlRequest createShortUrlRequest) {
    final String key = generateUniqueShortUrl();

    final Account acc = accountRepository.findById(currentAccountId())
        .orElseThrow(() -> new AccountNotFoundException(currentAccountId()));

    final ShortUrl shortUrl = ShortUrl.builder()
        .shortKey(key)
        .redirectType(createShortUrlRequest.redirectType())
        .longUrl(createShortUrlRequest.longUrl())
        .expiresAt(createShortUrlRequest.expiresAt())
        .createdBy(acc)
        .build();

    final ShortUrl created = shortUrlRepository.saveAndFlush(shortUrl);
    return toResponse(created);
  }

  public ShortUrlResponse getUrlByShortCode(String shortCode) {
    final ShortUrl shortUrl = shortUrlRepository.findById(shortCode)
        .orElseThrow(() -> new ShortCodeNotFoundException(shortCode));
    return toResponse(shortUrl);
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

  private UUID currentAccountId() {
    String principal = org.springframework.security.core.context.SecurityContextHolder
        .getContext().getAuthentication().getName();
    return UUID.fromString(principal);
  }

  private ShortUrlResponse toResponse(ShortUrl shortUrl) {
    return ShortUrlResponse.builder()
        .shortKey(shortUrl.getShortKey())
        .longUrl(shortUrl.getLongUrl())
        .redirectType(shortUrl.getRedirectType())
        .expiresAt(shortUrl.getExpiresAt())
        .createdAt(shortUrl.getCreatedAt())
        .updatedAt(shortUrl.getUpdatedAt())
        .createdBy(shortUrl.getCreatedBy().getId())
        .build();
  }
}
