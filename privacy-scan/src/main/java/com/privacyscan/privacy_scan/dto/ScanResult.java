
package com.privacyscan.privacy_scan.dto;

public class ScanResult {

    private int totalFindings;

    private int emailCount;

    private int phoneCount;

    private int privacyScore;

    public ScanResult(int totalFindings, int emailCount,
                      int phoneCount, int privacyScore) {

        this.totalFindings = totalFindings;
        this.emailCount = emailCount;
        this.phoneCount = phoneCount;
        this.privacyScore = privacyScore;
    }

    public int getTotalFindings() {
        return totalFindings;
    }

    public int getEmailCount() {
        return emailCount;
    }

    public int getPhoneCount() {
        return phoneCount;
    }

    public int getPrivacyScore() {
        return privacyScore;
    }
}
