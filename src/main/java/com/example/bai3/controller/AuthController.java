package com.example.bai3.controller;

import com.example.bai3.dto.CreateRefreshTokenRequest;
import com.example.bai3.dto.LogoutAllDevicesRequest;
import com.example.bai3.dto.LogoutRequest;
import com.example.bai3.entity.RefreshToken;
import com.example.bai3.service.RefreshTokenService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final RefreshTokenService refreshTokenService;

    public AuthController(RefreshTokenService refreshTokenService) {
        this.refreshTokenService = refreshTokenService;
    }

    @PostMapping("/refresh-token")
    public ResponseEntity<Map<String, String>> createRefreshToken(
            @RequestBody CreateRefreshTokenRequest request,
            @RequestHeader(value = "X-Device-Id", required = false) String deviceIdHeader) {
        String deviceId = deviceIdHeader != null ? deviceIdHeader : request.deviceId();
        RefreshToken refreshToken = refreshTokenService.createRefreshToken(request.userId(), deviceId);

        return ResponseEntity.ok(Map.of(
                "refreshToken", refreshToken.getToken(),
                "deviceId", refreshToken.getDeviceId()
        ));
    }

    @PostMapping("/logout")
    public ResponseEntity<Map<String, String>> logout(@RequestBody LogoutRequest request) {
        refreshTokenService.logoutCurrentDevice(request.userId(), request.deviceId());

        return ResponseEntity.ok(Map.of(
                "message", "Current device session has been logged out"
        ));
    }

    @PostMapping("/logoutAllDevices")
    public ResponseEntity<Map<String, String>> logoutAllDevices(@RequestBody LogoutAllDevicesRequest request) {
        refreshTokenService.logoutAllDevices(request.userId());

        return ResponseEntity.ok(Map.of(
                "message", "All device sessions have been logged out"
        ));
    }
}
