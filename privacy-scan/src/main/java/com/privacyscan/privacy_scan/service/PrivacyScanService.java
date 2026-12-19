
package com.privacyscan.privacy_scan.service;

import org.springframework.stereotype.Service;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.time.LocalDateTime;

import com.privacyscan.privacy_scan.dto.ScanResult;
import com.privacyscan.privacy_scan.entity.ScanHistory;
import com.privacyscan.privacy_scan.entity.ScanFinding;
import com.privacyscan.privacy_scan.repository.ScanHistoryRepository;
import com.privacyscan.privacy_scan.repository.ScanFindingRepository;


@Service
public class PrivacyScanService {

    // Repository connections
    private final ScanHistoryRepository scanHistoryRepository;
    private final ScanFindingRepository scanFindingRepository;

    // Constructor
    public PrivacyScanService(
            ScanHistoryRepository scanHistoryRepository,
            ScanFindingRepository scanFindingRepository) {

        this.scanHistoryRepository = scanHistoryRepository;
        this.scanFindingRepository = scanFindingRepository;
    }

    // Email detection pattern
    private static final Pattern EMAIL_PATTERN =
            Pattern.compile("[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}");

    // Indian phone number detection pattern
    private static final Pattern PHONE_PATTERN =
            Pattern.compile("(?:\\+91|91)?[6-9][0-9]{9}");

    // Mask email
    public String maskEmail(String email) {

        int atIndex = email.indexOf("@");

        if (atIndex <= 1) {
            return email;
        }

        String firstLetter = email.substring(0, 1);
        String domain = email.substring(atIndex);

        return firstLetter + "***" + domain;
    }

    // Mask phone number
    public String maskPhone(String phone) {

        if (phone.length() < 4) {
            return phone;
        }

        String firstTwo = phone.substring(0, 2);
        String lastTwo = phone.substring(phone.length() - 2);

        int middleLength = phone.length() - 4;

        String maskedPart = "*".repeat(middleLength);

        return firstTwo + maskedPart + lastTwo;
    }

    // Calculate privacy score
    public int calculatePrivacyScore(int emailCount, int phoneCount) {

        int score = 100;

        score = score - (emailCount * 10);
        score = score - (phoneCount * 15);

        if (score < 0) {
            score = 0;
        }

        return score;
    }

    // Perform scan and save scan history

public ScanResult performScan(String text) {

    int emailCount = 0;
    int phoneCount = 0;

    // Create scan history
    ScanHistory scanHistory = new ScanHistory();

    // Detect emails
    Matcher emailMatcher = EMAIL_PATTERN.matcher(text);

    while (emailMatcher.find()) {

        String email = emailMatcher.group();
        String maskedEmail = maskEmail(email);

        emailCount++;

        ScanFinding finding = new ScanFinding();
        finding.setDataType("EMAIL");
        finding.setMaskedValue(maskedEmail);
        finding.setRiskLevel("HIGH");
        finding.setScanHistory(scanHistory);

        scanHistory.getFindings().add(finding);
    }

    // Detect phone numbers
    Matcher phoneMatcher = PHONE_PATTERN.matcher(text);

    while (phoneMatcher.find()) {

        String phone = phoneMatcher.group();
        String maskedPhone = maskPhone(phone);

        phoneCount++;

        ScanFinding finding = new ScanFinding();
        finding.setDataType("PHONE");
        finding.setMaskedValue(maskedPhone);
        finding.setRiskLevel("MEDIUM");
        finding.setScanHistory(scanHistory);

        scanHistory.getFindings().add(finding);
    }

    int totalFindings = emailCount + phoneCount;

    int privacyScore =
            calculatePrivacyScore(emailCount, phoneCount);

    // Set scan history details
    scanHistory.setScanDate(LocalDateTime.now());
    scanHistory.setTotalFindings(totalFindings);
    scanHistory.setPrivacyScore(privacyScore);
    scanHistory.setStatus("COMPLETED");

    // Save scan and its findings in MySQL
    scanHistoryRepository.save(scanHistory);

    return new ScanResult(
            totalFindings,
            emailCount,
            phoneCount,
            privacyScore
    );
}
   }

