package com.talentrox.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "bids")
public class Bid {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @ManyToOne
    @JoinColumn(name = "freelancer_id", nullable = false)
    private User freelancer;

    @Column(nullable = false)
    private BigDecimal amount;

    private String proposal;

    @Enumerated(EnumType.STRING)
    private BidStatus status = BidStatus.PENDING;

    private LocalDateTime createdAt = LocalDateTime.now();

    public Bid() {
    }

    public Bid(Long id, Project project, User freelancer, BigDecimal amount, String proposal, BidStatus status,
            LocalDateTime createdAt) {
        this.id = id;
        this.project = project;
        this.freelancer = freelancer;
        this.amount = amount;
        this.proposal = proposal;
        this.status = status != null ? status : BidStatus.PENDING;
        this.createdAt = createdAt != null ? createdAt : LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Project getProject() {
        return project;
    }

    public void setProject(Project project) {
        this.project = project;
    }

    public User getFreelancer() {
        return freelancer;
    }

    public void setFreelancer(User freelancer) {
        this.freelancer = freelancer;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public String getProposal() {
        return proposal;
    }

    public void setProposal(String proposal) {
        this.proposal = proposal;
    }

    public BidStatus getStatus() {
        return status;
    }

    public void setStatus(BidStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public enum BidStatus {
        PENDING,
        ACCEPTED,
        REJECTED
    }

    public static BidBuilder builder() {
        return new BidBuilder();
    }

    public static class BidBuilder {
        private Long id;
        private Project project;
        private User freelancer;
        private BigDecimal amount;
        private String proposal;
        private BidStatus status;
        private LocalDateTime createdAt;

        public BidBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public BidBuilder project(Project project) {
            this.project = project;
            return this;
        }

        public BidBuilder freelancer(User freelancer) {
            this.freelancer = freelancer;
            return this;
        }

        public BidBuilder amount(BigDecimal amount) {
            this.amount = amount;
            return this;
        }

        public BidBuilder proposal(String proposal) {
            this.proposal = proposal;
            return this;
        }

        public BidBuilder status(BidStatus status) {
            this.status = status;
            return this;
        }

        public BidBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public Bid build() {
            return new Bid(id, project, freelancer, amount, proposal, status, createdAt);
        }
    }
}
