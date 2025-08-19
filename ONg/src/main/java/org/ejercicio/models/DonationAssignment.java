package org.ejercicio.models;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "donation_assignment")
public class DonationAssignment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "assignment_id")
    private long assignmentId;

    @ManyToOne
    @JoinColumn(name = "donation_id")
    private Donation donation;

    @Column(name = "notes")
    private String notes;

    @Column(name = "assigned_date")
    private LocalDateTime assignedDate;

    public DonationAssignment(Donation donation, String notes, LocalDateTime assignedDate) {
        this.donation = donation;
        this.notes = notes;
        this.assignedDate = assignedDate;
    }

    public DonationAssignment(){}

    public long getAssignmentId() {
        return assignmentId;
    }

    public void setAssignmentId(long assignmentId) {
        this.assignmentId = assignmentId;
    }

    public Donation getDonation() {
        return donation;
    }

    public void setDonation(Donation donation) {
        this.donation = donation;
    }

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public LocalDateTime getAssignedDate() {
        return assignedDate;
    }

    public void setAssignedDate(LocalDateTime assignedDate) {
        this.assignedDate = assignedDate;
    }
}
