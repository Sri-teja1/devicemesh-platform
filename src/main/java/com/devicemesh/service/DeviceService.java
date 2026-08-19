package com.devicemesh.service;

import com.devicemesh.dto.DeviceRequest;
import com.devicemesh.exception.ResourceNotFoundException;
import com.devicemesh.model.Device;
import com.devicemesh.model.DeviceStatus;
import com.devicemesh.repository.DeviceRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DeviceService {

    private final DeviceRepository deviceRepository;

    public DeviceService(DeviceRepository deviceRepository) {
        this.deviceRepository = deviceRepository;
    }

    public Device registerDevice(DeviceRequest request) {
        deviceRepository.findBySerialNumber(request.getSerialNumber()).ifPresent(d -> {
            throw new IllegalArgumentException("Device with serialNumber " + request.getSerialNumber() + " already registered");
        });

        Device device = new Device();
        device.setSerialNumber(request.getSerialNumber());
        device.setSiteId(request.getSiteId());
        device.setDeviceType(request.getDeviceType());
        device.setStatus(DeviceStatus.PROVISIONED);
        return deviceRepository.save(device);
    }

    public Device getDevice(String id) {
        return deviceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Device not found: " + id));
    }

    public List<Device> listDevices(String siteId, DeviceStatus status) {
        if (siteId != null) {
            return deviceRepository.findBySiteId(siteId);
        }
        if (status != null) {
            return deviceRepository.findByStatus(status);
        }
        return deviceRepository.findAll();
    }

    public Device updateStatus(String id, DeviceStatus status) {
        Device device = getDevice(id);
        device.setStatus(status);
        return deviceRepository.save(device);
    }

    public void decommission(String id) {
        Device device = getDevice(id);
        device.setStatus(DeviceStatus.DECOMMISSIONED);
        deviceRepository.save(device);
    }
}
