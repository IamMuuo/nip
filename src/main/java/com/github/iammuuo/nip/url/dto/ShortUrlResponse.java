package com.github.iammuuo.nip.url.dto;

import java.time.Instant;
import java.util.UUID;

import com.github.iammuuo.nip.url.entity.RedirectType;

import lombok.Builder;

@Builder
public record ShortUrlResponse(
    String shortKey,
    String longUrl,
    RedirectType redirectType,
    UUID createdBy,
    Instant expiresAt,
    Instant createdAt,
    Instant updatedAt) {
}
