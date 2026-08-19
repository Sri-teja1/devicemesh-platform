package com.devicemesh.service;

import com.devicemesh.dto.DeviceRequest;
import com.devicemesh.exception.ResourceNotFoundException;
import com.devicemesh.model.Device;
import com.devicemesh.model.DeviceStatus;
import com.devicemesh.repository.DeviceRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class DeviceServiceTest {

    @Mock
    private DeviceRepository deviceRepository;

    @InjectMocks
    private DeviceService deviceService;

    private DeviceRequest request;

    @BeforeEach
    void setUp() {
        request = new DeviceRequest();
        request.setSerialNumber("SN-1001");
        request.setSiteId("SITE-A");
        request.setDeviceType("SENSOR");
    }

    @Test
    void registerDevice_savesNewDevice_whenSerialNumberUnused() {
        when(deviceRepository.findBySerialNumber("SN-1001")).thenReturn(Optional.empty());
        when(deviceRepository.save(any(Device.class))).thenAnswer(inv -> inv.getArgument(0));

        Device saved = deviceService.registerDevice(request);

        assertThat(saved.getSerialNumber()).isEqualTo("SN-1001");
        assertThat(saved.getStatus()).isEqualTo(DeviceStatus.PROVISIONED);
        verify(deviceRepository).save(any(Device.class));
    }

    @Test
    void registerDevice_throws_whenSerialNumberAlreadyRegistered() {
        when(deviceRepository.findBySerialNumber("SN-1001")).thenReturn(Optional.of(new Device()));

        assertThatThrownBy(() -> deviceService.registerDevice(request))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("already registered");

        verify(deviceRepository, never()).save(any());
    }

    @Test
    void getDevice_throwsNotFound_whenMissing() {
        when(deviceRepository.findById("missing-id")).thenReturn(Optional.empty());

        assertThatThrownBy(() -> deviceService.getDevice("missing-id"))
                .isInstanceOf(ResourceNotFoundException.class);
    }

    @Test
    void updateStatus_updatesAndSavesDevice() {
        Device device = new Device();
        device.setId("dev-1");
        device.setStatus(DeviceStatus.PROVISIONED);

        when(deviceRepository.findById("dev-1")).thenReturn(Optional.of(device));
        when(deviceRepository.save(any(Device.class))).thenAnswer(inv -> inv.getArgument(0));

        Device updated = deviceService.updateStatus("dev-1", DeviceStatus.OFFLINE);

        assertThat(updated.getStatus()).isEqualTo(DeviceStatus.OFFLINE);
    }
}
