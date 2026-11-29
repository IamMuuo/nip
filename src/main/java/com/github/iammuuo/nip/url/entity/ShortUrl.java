package com.github.iammuuo.nip.url.entity;

import java.time.Instant;

import com.github.iammuuo.nip.account.entity.Account;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "short_urls")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ShortUrl {

  @Id
  @Column(name = "short_key", nullable = false)
  private String shortKey;

  @Column(name = "long_url", nullable = false, columnDefinition = "TEXT")
  private String longUrl;

  @Builder.Default
  @Convert(converter = RedirectTypeConverter.class)
  @Column(name = "redirect_type", nullable = false)
  private RedirectType redirectType = RedirectType.TEMPORARY;

  @ManyToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "created_by")
  private Account createdBy;

  @Column(name = "expires_at")
  private Instant expiresAt;

  @Column(name = "created_at", nullable = false, updatable = false)
  private Instant createdAt;

  @Column(name = "updated_at", nullable = false)
  private Instant updatedAt;

  @PrePersist
  protected void onCreate() {
    Instant now = Instant.now();
    if (redirectType == null) {
      redirectType = RedirectType.TEMPORARY;
    }
    createdAt = now;
    updatedAt = now;
  }

  @PreUpdate
  protected void onUpdate() {
    updatedAt = Instant.now();
  }

}
