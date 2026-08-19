package com.devicemesh.repository;

import com.devicemesh.model.Device;
import com.devicemesh.model.DeviceStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DeviceRepository extends JpaRepository<Device, String> {
    Optional<Device> findBySerialNumber(String serialNumber);
    List<Device> findBySiteId(String siteId);
    List<Device> findByStatus(DeviceStatus status);
}
