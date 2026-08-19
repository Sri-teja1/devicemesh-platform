package com.devicemesh.service;

import com.devicemesh.dto.TelemetryRequest;
import com.devicemesh.model.Device;
import com.devicemesh.model.DeviceStatus;
import com.devicemesh.model.Telemetry;
import com.devicemesh.repository.DeviceRepository;
import com.devicemesh.repository.TelemetryRepository;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;

@Service
public class TelemetryService {

    private final TelemetryRepository telemetryRepository;
    private final DeviceRepository deviceRepository;
    private final DeviceService deviceService;

    public TelemetryService(TelemetryRepository telemetryRepository,
                             DeviceRepository deviceRepository,
                             DeviceService deviceService) {
        this.telemetryRepository = telemetryRepository;
        this.deviceRepository = deviceRepository;
        this.deviceService = deviceService;
    }

    @Retry(name = "telemetryIngest")
    public Telemetry ingest(String deviceId, TelemetryRequest request) {
        Device device = deviceService.getDevice(deviceId);

        Telemetry telemetry = new Telemetry();
        telemetry.setDeviceId(deviceId);
        telemetry.setMetricName(request.getMetricName());
        telemetry.setMetricValue(request.getMetricValue());
        Telemetry saved = telemetryRepository.save(telemetry);

        device.setLastSeenAt(Instant.now());
        if (device.getStatus() == DeviceStatus.PROVISIONED || device.getStatus() == DeviceStatus.OFFLINE) {
            device.setStatus(DeviceStatus.ONLINE);
        }
        deviceRepository.save(device);

        return saved;
    }

    public List<Telemetry> history(String deviceId) {
        deviceService.getDevice(deviceId);
        return telemetryRepository.findByDeviceIdOrderByRecordedAtDesc(deviceId);
    }
}
