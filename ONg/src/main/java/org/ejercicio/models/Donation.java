package org.ejercicio.models;

import jakarta.persistence.*;
import org.ejercicio.enums.DonorTypes;
import org.ejercicio.enums.Status;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "donation")
public class Donation {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "donation_id")
    private long donationId;

    @Column(name = "donor_name")
    private String donorName;

    @Column(name = "donor_type")
    private DonorTypes donorType;

    @Column(name = "amount", precision = 12, scale = 2)
    private BigDecimal amount;

    @Column(name = "donation_date")
    private LocalDateTime donationDate;

    @Column(name = "category", length = 50)
    private String category;

    @Column(name = "status")
    private Status status;

    @OneToMany(mappedBy = "donation")
    private List<DonationAssignment> assignments;


    public Donation(String donorName, DonorTypes donorType, BigDecimal amount, LocalDateTime donationDate, String category, Status status) {
        this.donorName = donorName;
        this.donorType = donorType;
        this.amount = amount;
        this.donationDate = donationDate;
        this.category = category;
        this.status = status;
    }
    public Donation(){}

    public long getDonationId() {
        return donationId;
    }

    public void setDonationId(long donationId) {
        this.donationId = donationId;
    }

    public String getDonorName() {
        return donorName;
    }

    public void setDonorName(String donorName) {
        this.donorName = donorName;
    }

    public DonorTypes getDonorType() {
        return donorType;
    }

    public void setDonorType(DonorTypes donorType) {
        this.donorType = donorType;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public LocalDateTime getDonationDate() {
        return donationDate;
    }

    public void setDonationDate(LocalDateTime donationDate) {
        this.donationDate = donationDate;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    public List<DonationAssignment> getAssignments() {
        return assignments;
    }

    public void setAssignments(List<DonationAssignment> assignments) {
        this.assignments = assignments;
    }
}
