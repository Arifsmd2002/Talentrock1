package com.talentrox.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "milestones")
public class Milestone {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "project_id", nullable = false)
    private Project project;

    @Column(nullable = false)
    private String title;

    private String description;

    @Column(nullable = false)
    private BigDecimal amount;

    @Enumerated(EnumType.STRING)
    private MilestoneStatus status = MilestoneStatus.PENDING;

    private LocalDateTime createdAt = LocalDateTime.now();

    public Milestone() {
    }

    public Milestone(Long id, Project project, String title, String description, BigDecimal amount,
            MilestoneStatus status, LocalDateTime createdAt) {
        this.id = id;
        this.project = project;
        this.title = title;
        this.description = description;
        this.amount = amount;
        this.status = status != null ? status : MilestoneStatus.PENDING;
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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public MilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(MilestoneStatus status) {
        this.status = status;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public enum MilestoneStatus {
        PENDING,
        PAID,
        CANCELLED
    }

    public static MilestoneBuilder builder() {
        return new MilestoneBuilder();
    }

    public static class MilestoneBuilder {
        private Long id;
        private Project project;
        private String title;
        private String description;
        private BigDecimal amount;
        private MilestoneStatus status;
        private LocalDateTime createdAt;

        public MilestoneBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public MilestoneBuilder project(Project project) {
            this.project = project;
            return this;
        }

        public MilestoneBuilder title(String title) {
            this.title = title;
            return this;
        }

        public MilestoneBuilder description(String description) {
            this.description = description;
            return this;
        }

        public MilestoneBuilder amount(BigDecimal amount) {
            this.amount = amount;
            return this;
        }

        public MilestoneBuilder status(MilestoneStatus status) {
            this.status = status;
            return this;
        }

        public MilestoneBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public Milestone build() {
            return new Milestone(id, project, title, description, amount, status, createdAt);
        }
    }
}
