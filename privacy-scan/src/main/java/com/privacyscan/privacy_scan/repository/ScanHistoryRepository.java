package com.privacyscan.privacy_scan.repository;

import com.privacyscan.privacy_scan.entity.ScanHistory;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ScanHistoryRepository extends JpaRepository<ScanHistory, Long> {

}