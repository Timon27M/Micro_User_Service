package org.example.microuserservice.entities;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "user_profile")
@Getter
@Setter
public class UserProfile {
    @Id
    @Column(name = "user_id", nullable = false, updatable = false)
    private UUID userId;

    @Column(name = "email", nullable = false, unique = true, length = 100)
    private String email;

    @Column(name = "first_name", length = 100)
    private String firstName;

    @Column(name = "last_name", length = 100)
    private String lastName;

    @Column(name = "phone", unique = true, length = 12)
    private String phone;

    @Column(name = "date_of_birth")
    private LocalDate dateOfBirth;

    @Column(name = "country", length = 40)
    private String country;

    @Column(name = "citizenship", length = 40)
    private String citizenship;

    @Enumerated(EnumType.STRING)
    @Column(name = "accept_status", nullable = false, length = 40)
    private AcceptStatus acceptStatus = AcceptStatus.REJECTED;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @UpdateTimestamp
    @Column(name = "updated_at")
    private Instant updatedAt;

    public UserProfile(UUID userId, String email, String firstName, String lastName, String phone) {
        this.userId = userId;
        this.email = email;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phone = phone;
    }

    protected UserProfile() {}

    public enum AcceptStatus {
        ACCEPT,
        REJECTED
    }

    // Вспомогательные методы для работы с enum
    @Transient
    public AcceptStatus getAcceptStatusEnum() {
        return this.acceptStatus;
    }

    public void setAcceptStatusEnum(AcceptStatus status) {
        this.acceptStatus = status;
    }

    public boolean isAccepted() {
        return this.acceptStatus == AcceptStatus.ACCEPT;
    }

    public boolean isRejected() {
        return this.acceptStatus == AcceptStatus.REJECTED;
    }
}