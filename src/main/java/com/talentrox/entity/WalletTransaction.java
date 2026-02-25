package com.talentrox.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "wallet_transactions")
public class WalletTransaction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "wallet_id", nullable = false)
    private Wallet wallet;

    @Column(nullable = false)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private TransactionType type;

    private String description;

    private LocalDateTime timestamp = LocalDateTime.now();

    public WalletTransaction() {
    }

    public WalletTransaction(Long id, Wallet wallet, BigDecimal amount, TransactionType type, String description,
            LocalDateTime timestamp) {
        this.id = id;
        this.wallet = wallet;
        this.amount = amount;
        this.type = type;
        this.description = description;
        this.timestamp = timestamp != null ? timestamp : LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Wallet getWallet() {
        return wallet;
    }

    public void setWallet(Wallet wallet) {
        this.wallet = wallet;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public enum TransactionType {
        DEPOSIT,
        WITHDRAWAL,
        PAYMENT_SENT,
        PAYMENT_RECEIVED,
        COMMISSION
    }

    public static WalletTransactionBuilder builder() {
        return new WalletTransactionBuilder();
    }

    public static class WalletTransactionBuilder {
        private Long id;
        private Wallet wallet;
        private BigDecimal amount;
        private TransactionType type;
        private String description;
        private LocalDateTime timestamp;

        public WalletTransactionBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public WalletTransactionBuilder wallet(Wallet wallet) {
            this.wallet = wallet;
            return this;
        }

        public WalletTransactionBuilder amount(BigDecimal amount) {
            this.amount = amount;
            return this;
        }

        public WalletTransactionBuilder type(TransactionType type) {
            this.type = type;
            return this;
        }

        public WalletTransactionBuilder description(String description) {
            this.description = description;
            return this;
        }

        public WalletTransactionBuilder timestamp(LocalDateTime timestamp) {
            this.timestamp = timestamp;
            return this;
        }

        public WalletTransaction build() {
            return new WalletTransaction(id, wallet, amount, type, description, timestamp);
        }
    }
}
