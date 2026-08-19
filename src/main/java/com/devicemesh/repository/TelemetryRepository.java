package com.devicemesh.repository;

import com.devicemesh.model.Telemetry;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TelemetryRepository extends JpaRepository<Telemetry, String> {
    List<Telemetry> findByDeviceIdOrderByRecordedAtDesc(String deviceId);
}
