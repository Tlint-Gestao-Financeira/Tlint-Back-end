package com.tlint.backend.modules.container.entity;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import com.tlint.backend.modules.user.entity.User;
import jakarta.persistence.*;

@Entity
@Table(name = "containers")
public class Container {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 160)
    private String name;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ContainerType type;

    @Column(nullable = false)
    private BigDecimal currentAmount;

    @Column(nullable = true)
    private BigDecimal targetAmount;

    @Column(nullable = true)
    private LocalDate deadline;

    @Column(nullable = false)
    private LocalDateTime createdAt;

    @Column(nullable = false)
    private LocalDateTime updatedAt;

    private LocalDateTime deletedAt;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    protected Container() {
    }

    public Container(User user, String name, ContainerType type, BigDecimal currentAmount) {
        this.user = user;
        this.name = name;
        this.type = type;
        this.currentAmount = currentAmount;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public Container(User user, String name, ContainerType type, BigDecimal currentAmount, BigDecimal targetAmount,
            LocalDate deadline) {
        this.user = user;
        this.name = name;
        this.type = type;
        this.currentAmount = currentAmount;
        this.targetAmount = targetAmount;
        this.deadline = deadline;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public ContainerType getType() {
        return type;
    }

    public BigDecimal getCurrentAmount() {
        return currentAmount;
    }

    public BigDecimal getTargetAmount() {
        return targetAmount;
    }

    public LocalDate getDeadline() {
        return deadline;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public LocalDateTime getDeletedAt() {
        return deletedAt;
    }

    public User getUser() {
        return user;
    }
}
