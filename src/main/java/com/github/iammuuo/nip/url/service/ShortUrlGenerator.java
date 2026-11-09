package com.github.iammuuo.nip.url.service;

import org.springframework.stereotype.Service;

import java.security.SecureRandom;

@Service
public class ShortUrlGenerator {
  private static final String ALPHABET = "123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
  private static final Integer KEY_LENGTH = 7;
  private static final SecureRandom random = new SecureRandom();

  ShortUrlGenerator() {
  }

  public String generate() {
    final StringBuilder sb = new StringBuilder();

    for (int i = 0; i < KEY_LENGTH; i++) {
      sb.append(ALPHABET.charAt(random.nextInt(ALPHABET.length())));
    }

    return sb.toString();
  }

}
