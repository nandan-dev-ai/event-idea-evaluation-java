package com.iep.demo.iep.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;


@Entity
@Table(name="events")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Event {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    private String title;
    private String status;

    private LocalDate eventLaunchDate;
    private LocalDate eventSubmissionStartDate;
    private LocalDate eventSubmissionEndDate;

    @Column(updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LocalDate getEventLaunchDate() {
        return eventLaunchDate;
    }

    public void setEventLaunchDate(LocalDate eventLaunchDate) {
        this.eventLaunchDate = eventLaunchDate;
    }

    public LocalDate getEventSubmissionStartDate() {
        return eventSubmissionStartDate;
    }

    public void setEventSubmissionStartDate(LocalDate eventSubmissionStartDate) {
        this.eventSubmissionStartDate = eventSubmissionStartDate;
    }

    public LocalDate getEventSubmissionEndDate() {
        return eventSubmissionEndDate;
    }

    public void setEventSubmissionEndDate(LocalDate eventSubmissionEndDate) {
        this.eventSubmissionEndDate = eventSubmissionEndDate;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public LocalDateTime getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(LocalDateTime updatedAt) {
        this.updatedAt = updatedAt;
    }
}
