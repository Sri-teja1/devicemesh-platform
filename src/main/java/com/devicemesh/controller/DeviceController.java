package com.devicemesh.controller;

import com.devicemesh.dto.DeviceRequest;
import com.devicemesh.model.Device;
import com.devicemesh.model.DeviceStatus;
import com.devicemesh.service.DeviceService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/devices")
public class DeviceController {

    private final DeviceService deviceService;

    public DeviceController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    @PostMapping
    public ResponseEntity<Device> register(@Valid @RequestBody DeviceRequest request) {
        Device device = deviceService.registerDevice(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(device);
    }

    @GetMapping("/{id}")
    public Device get(@PathVariable String id) {
        return deviceService.getDevice(id);
    }

    @GetMapping
    public List<Device> list(@RequestParam(required = false) String siteId,
                              @RequestParam(required = false) DeviceStatus status) {
        return deviceService.listDevices(siteId, status);
    }

    @PatchMapping("/{id}/status")
    public Device updateStatus(@PathVariable String id, @RequestParam DeviceStatus status) {
        return deviceService.updateStatus(id, status);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> decommission(@PathVariable String id) {
        deviceService.decommission(id);
        return ResponseEntity.noContent().build();
    }
}
