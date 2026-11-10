package com.github.iammuuo.nip.account.service;

import java.util.UUID;

import org.slf4j.Logger;
import org.springframework.stereotype.Service;

import com.github.iammuuo.nip.account.dto.AccountCreatedResponse;
import com.github.iammuuo.nip.account.dto.AccountResponse;
import com.github.iammuuo.nip.account.dto.CreateAccountRequest;
import com.github.iammuuo.nip.account.entity.Account;
import com.github.iammuuo.nip.account.repository.AccountRepository;
import com.github.iammuuo.nip.account.service.exceptions.AccountNotFoundException;
import com.github.iammuuo.nip.authz.dto.ApiKeyCreatedResponse;
import com.github.iammuuo.nip.authz.dto.CreateApiKeyRequest;
import com.github.iammuuo.nip.authz.service.ApiKeyService;

/**
 * AccountService
 */
@Service
public class AccountService {

  private final AccountRepository repository;
  private final ApiKeyService apiKeyService;
  private final Logger logger;

  AccountService(AccountRepository repository, ApiKeyService apiKeyService) {
    this.repository = repository;
    this.apiKeyService = apiKeyService;
    this.logger = org.slf4j.LoggerFactory.getLogger(AccountRepository.class);
  }

  public AccountCreatedResponse createAccount(CreateAccountRequest request) {
    try {
      final Account account = Account.builder().name(request.name()).description(request.description()).build();
      final Account saved = repository.save(account);
      final CreateApiKeyRequest createApiKeyRequest = CreateApiKeyRequest.builder().label("Default api key").build();
      final ApiKeyCreatedResponse apiKeyCreatedResponse = apiKeyService.createApiKey(createApiKeyRequest, account);

      this.logger.info("Default api key for user {} created successfully!", account.getId());
      return toAccountCreatedResponse(saved, apiKeyCreatedResponse);

    } catch (Exception e) {
      logger.info("Failed to save new account | {}", e.getMessage());
    }
    return null;
  }

  public AccountResponse getAccountById(UUID id) {
    final Account account = repository.findById(id).orElseThrow(() -> new AccountNotFoundException(id));
    return toResponse(account);
  }

  public AccountResponse toResponse(Account account) {
    return AccountResponse.builder()
        .id(account.getId())
        .name(account.getName())
        .description(account.getDescription())
        .active(account.isActive())
        .updatedAt(account.getUpdatedAt())
        .createdAt(account.getCreatedAt()).build();
  }

  public AccountCreatedResponse toAccountCreatedResponse(Account account, ApiKeyCreatedResponse apiKeyCreatedResponse) {
    return AccountCreatedResponse.builder()
        .id(account.getId())
        .name(account.getName())
        .description(account.getDescription())
        .active(account.isActive())
        .updatedAt(account.getUpdatedAt())
        .createdAt(account.getCreatedAt())
        .authorization(apiKeyCreatedResponse)
        .build();
  }

}
