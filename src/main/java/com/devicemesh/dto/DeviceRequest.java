package com.devicemesh.dto;

import jakarta.validation.constraints.NotBlank;

public class DeviceRequest {

    @NotBlank(message = "serialNumber is required")
    private String serialNumber;

    @NotBlank(message = "siteId is required")
    private String siteId;

    @NotBlank(message = "deviceType is required")
    private String deviceType;

    public String getSerialNumber() { return serialNumber; }
    public void setSerialNumber(String serialNumber) { this.serialNumber = serialNumber; }

    public String getSiteId() { return siteId; }
    public void setSiteId(String siteId) { this.siteId = siteId; }

    public String getDeviceType() { return deviceType; }
    public void setDeviceType(String deviceType) { this.deviceType = deviceType; }
}
