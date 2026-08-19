package com.devicemesh.controller;

import com.devicemesh.dto.TelemetryRequest;
import com.devicemesh.model.Telemetry;
import com.devicemesh.service.TelemetryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/devices/{deviceId}/telemetry")
public class TelemetryController {

    private final TelemetryService telemetryService;

    public TelemetryController(TelemetryService telemetryService) {
        this.telemetryService = telemetryService;
    }

    @PostMapping
    public ResponseEntity<Telemetry> ingest(@PathVariable String deviceId,
                                             @Valid @RequestBody TelemetryRequest request) {
        Telemetry saved = telemetryService.ingest(deviceId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping
    public List<Telemetry> history(@PathVariable String deviceId) {
        return telemetryService.history(deviceId);
    }
}
