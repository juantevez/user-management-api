package com.company.domain.model;

import lombok.*;

import java.time.LocalDateTime;

/**
 * CAPA DE DOMINIO - Modelo de Usuario
 * Esta clase representa la entidad de negocio pura, sin dependencias de frameworks
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class User {

    private Long id;
    private String username;
    private String email;
    private String password;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String profilePictureUrl;
    private Role role;
    private UserStatus status;
    private Boolean emailVerified;
    private LocalDateTime lastLogin;
    private LocalDateTime lastPasswordChange;
    private Integer failedLoginAttempts;
    private LocalDateTime accountLockedUntil;
    private Boolean twoFactorEnabled;
    private String language;
    private String timezone;
    private String department;
    private String jobTitle;
    private String employeeId;
    private Long managerId;
    private Boolean termsAccepted;
    private LocalDateTime termsAcceptedDate;
    private Boolean privacyPolicyAccepted;
    private Boolean marketingEmailsEnabled;
    private String notes;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private Long createdBy;
    private Long updatedBy;

    public enum Role {
        USER, ADMIN, MANAGER, SUPPORT, DEVELOPER
    }

    public enum UserStatus {
        ACTIVE, INACTIVE, SUSPENDED, PENDING_VERIFICATION, LOCKED
    }

    // Lógica de negocio en el dominio
    public boolean isAccountLocked() {
        return accountLockedUntil != null &&
                LocalDateTime.now().isBefore(accountLockedUntil);
    }

    public boolean isActive() {
        return UserStatus.ACTIVE.equals(status) && !isAccountLocked();
    }

    public void incrementFailedLoginAttempts() {
        this.failedLoginAttempts = (this.failedLoginAttempts == null ? 0 : this.failedLoginAttempts) + 1;

        if (this.failedLoginAttempts >= 5) {
            this.accountLockedUntil = LocalDateTime.now().plusHours(1);
            this.status = UserStatus.LOCKED;
        }
    }

    public void resetFailedLoginAttempts() {
        this.failedLoginAttempts = 0;
        this.accountLockedUntil = null;
        if (UserStatus.LOCKED.equals(this.status)) {
            this.status = UserStatus.ACTIVE;
        }
    }

    public void updateLastLogin() {
        this.lastLogin = LocalDateTime.now();
    }
}
