
package com.privacyscan.privacy_scan.controller;

import com.privacyscan.privacy_scan.service.PrivacyScanService;
import org.springframework.web.bind.annotation.*;
import com.privacyscan.privacy_scan.dto.ScanResult;

@RestController
@RequestMapping("/api")
public class ScanController {

    private final PrivacyScanService privacyScanService;

    public ScanController(PrivacyScanService privacyScanService) {
        this.privacyScanService = privacyScanService;
    }


@PostMapping("/scan")
public ScanResult scanText(@RequestBody String text) {
    return privacyScanService.performScan(text);
}
}
