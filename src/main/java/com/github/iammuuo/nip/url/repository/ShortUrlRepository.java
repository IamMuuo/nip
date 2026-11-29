package com.github.iammuuo.nip.url.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.github.iammuuo.nip.url.entity.ShortUrl;

public interface ShortUrlRepository extends JpaRepository<ShortUrl, String> {
  boolean existsByShortKey(String shortKey);
}
