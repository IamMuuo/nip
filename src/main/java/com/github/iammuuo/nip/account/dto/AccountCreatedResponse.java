package com.github.iammuuo.nip.account.dto;

import java.time.Instant;
import java.util.UUID;

import com.github.iammuuo.nip.authz.dto.ApiKeyCreatedResponse;

import lombok.Builder;

@Builder
public record AccountCreatedResponse(
    UUID id,
    String name,
    String description,
    Boolean active,
    Instant createdAt,
    Instant updatedAt,
    ApiKeyCreatedResponse apiKey) {
}
