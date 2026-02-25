package com.talentrox.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "projects")
public class Project {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String title;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(nullable = false)
    private BigDecimal budget = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    private ProjectStatus status = ProjectStatus.PENDING;

    @ManyToOne
    @JoinColumn(name = "client_id", nullable = false)
    private User client;

    @ManyToOne
    @JoinColumn(name = "freelancer_id")
    private User freelancer;

    private LocalDateTime createdAt = LocalDateTime.now();

    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL)
    private List<Bid> bids;

    @OneToMany(mappedBy = "project", cascade = CascadeType.ALL)
    private List<Milestone> milestones;

    public Project() {
    }

    public Project(Long id, String title, String description, BigDecimal budget, ProjectStatus status, User client,
            User freelancer, LocalDateTime createdAt, List<Bid> bids, List<Milestone> milestones) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.budget = budget != null ? budget : BigDecimal.ZERO;
        this.status = status != null ? status : ProjectStatus.PENDING;
        this.client = client;
        this.freelancer = freelancer;
        this.createdAt = createdAt != null ? createdAt : LocalDateTime.now();
        this.bids = bids;
        this.milestones = milestones;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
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

    public BigDecimal getBudget() {
        return budget;
    }

    public void setBudget(BigDecimal budget) {
        this.budget = budget;
    }

    public ProjectStatus getStatus() {
        return status;
    }

    public void setStatus(ProjectStatus status) {
        this.status = status;
    }

    public User getClient() {
        return client;
    }

    public void setClient(User client) {
        this.client = client;
    }

    public User getFreelancer() {
        return freelancer;
    }

    public void setFreelancer(User freelancer) {
        this.freelancer = freelancer;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public List<Bid> getBids() {
        return bids;
    }

    public void setBids(List<Bid> bids) {
        this.bids = bids;
    }

    public List<Milestone> getMilestones() {
        return milestones;
    }

    public void setMilestones(List<Milestone> milestones) {
        this.milestones = milestones;
    }

    public enum ProjectStatus {
        PENDING,
        ACTIVE,
        COMPLETED,
        CANCELLED
    }

    public static ProjectBuilder builder() {
        return new ProjectBuilder();
    }

    public static class ProjectBuilder {
        private Long id;
        private String title;
        private String description;
        private BigDecimal budget;
        private ProjectStatus status;
        private User client;
        private User freelancer;
        private LocalDateTime createdAt;
        private List<Bid> bids;
        private List<Milestone> milestones;

        public ProjectBuilder id(Long id) {
            this.id = id;
            return this;
        }

        public ProjectBuilder title(String title) {
            this.title = title;
            return this;
        }

        public ProjectBuilder description(String description) {
            this.description = description;
            return this;
        }

        public ProjectBuilder budget(BigDecimal budget) {
            this.budget = budget;
            return this;
        }

        public ProjectBuilder status(ProjectStatus status) {
            this.status = status;
            return this;
        }

        public ProjectBuilder client(User client) {
            this.client = client;
            return this;
        }

        public ProjectBuilder freelancer(User freelancer) {
            this.freelancer = freelancer;
            return this;
        }

        public ProjectBuilder createdAt(LocalDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        public ProjectBuilder bids(List<Bid> bids) {
            this.bids = bids;
            return this;
        }

        public ProjectBuilder milestones(List<Milestone> milestones) {
            this.milestones = milestones;
            return this;
        }

        public Project build() {
            return new Project(id, title, description, budget, status, client, freelancer, createdAt, bids, milestones);
        }
    }
}
