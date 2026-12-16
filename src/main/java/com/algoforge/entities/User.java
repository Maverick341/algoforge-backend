package com.algoforge.entities;

import java.time.Instant;

import jakarta.persistence.AttributeOverride;
import jakarta.persistence.Index;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "users", indexes = {
        @Index(name = "idx_users_password_reset_token_hash", columnList = "password_reset_token_hash"),
        @Index(name = "idx_users_email_verification_token_hash", columnList = "email_verification_token_hash")
})
@AttributeOverride(name = "id", column = @Column(name = "user_id"))
@NoArgsConstructor
@Getter
@Setter
@ToString
public class User extends BaseEntity {
    // Public URL for the user's profile image.
    @Column(name = "avatar_url", nullable = false, columnDefinition = "text")
    private String avatarUrl = "https://placehold.co/600x400";

    // Local file path for an uploaded avatar.
    @Column(name = "avatar_localpath", nullable = false, columnDefinition = "text")
    private String avatarLocalpath = "";

    // Reserved for OAuth sign-in. To support more providers without adding columns to users,
    // store each linked account in a separate table keyed by provider and provider account ID.
    // Each row would reference the user who owns the linked account.

    // Google subject identifier.
    // @Column(name = "google_id", unique = true)
    // private String googleId;

    // GitHub account identifier.
    // @Column(name = "github_id", unique = true)
    // private String githubId;

    // Unique account handle.
    @Column(nullable = false, unique = true)
    private String username;

    @NonNull
    @Column(nullable = false, unique = true, length = 100)
    private String email;

    // Given name supplied during registration.
    @NonNull
    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;

    // Family name supplied during registration.
    @NonNull
    @Column(name = "last_name", nullable = false, length = 50)
    private String lastName;

    // Encoded password used to authenticate this user.
    @NonNull
    @Column(nullable = false)
    @ToString.Exclude
    private String password;

    @NonNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role = Role.USER;

    // Whether the user has confirmed ownership of the email address.
    @Column(name = "is_email_verified", nullable = false)
    private boolean isEmailVerified;

    // Hex-encoded SHA-256 hash of the current password reset token.
    @ToString.Exclude
    @Column(name = "password_reset_token_hash", length = 64)
    private String passwordResetTokenHash;

    // Time at which the password reset token expires.
    @Column(name = "password_reset_expires_at")
    private Instant passwordResetExpiresAt;

    // Reserved for refresh-token support. Storing one hash per user allows one refreshable session.
    // Signing in on a second device replaces the first device’s ability to refresh.
    // For multiple devices, store the hash and expiry on a UserSession linked to this user.
    // Create one UserSession per login so each device can refresh or sign out independently.
    //
    // Hex-encoded SHA-256 hash of the current refresh token.
    // @ToString.Exclude
    // @Column(name = "refresh_token_hash", length = 64)
    // private String refreshTokenHash;

    // Time at which the refresh token expires.
    // @Column(name = "refresh_token_expires_at")
    // private Instant refreshTokenExpiresAt;

    // Hex-encoded SHA-256 hash of the current email verification token.
    @ToString.Exclude
    @Column(name = "email_verification_token_hash", length = 64)
    private String emailVerificationTokenHash;

    // Time at which the email verification token expires.
    @Column(name = "email_verification_expires_at")
    private Instant emailVerificationExpiresAt;

    public String getFullName() {
        return firstName.strip() + " " + lastName.strip();
    }
}
