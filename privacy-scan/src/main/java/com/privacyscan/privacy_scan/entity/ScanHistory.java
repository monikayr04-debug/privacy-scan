
package com.privacyscan.privacy_scan.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "scan_history")
public class ScanHistory {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime scanDate;

    private int totalFindings;

    private int privacyScore;

    private String status;

    // One scan can have multiple findings
    @OneToMany(mappedBy = "scanHistory", cascade = CascadeType.ALL)
    private List<ScanFinding> findings = new ArrayList<>();

    public ScanHistory() {
    }

    public Long getId() {
        return id;
    }

    public LocalDateTime getScanDate() {
        return scanDate;
    }

    public void setScanDate(LocalDateTime scanDate) {
        this.scanDate = scanDate;
    }

    public int getTotalFindings() {
        return totalFindings;
    }

    public void setTotalFindings(int totalFindings) {
        this.totalFindings = totalFindings;
    }

    public int getPrivacyScore() {
        return privacyScore;
    }

    public void setPrivacyScore(int privacyScore) {
        this.privacyScore = privacyScore;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public List<ScanFinding> getFindings() {
        return findings;
    }
}
