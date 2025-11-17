package com.fream_v2.shipment_service.domain.shipment.domain.model;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

/**
 * 배송 추적 이력 값 객체
 */
@Getter
@Builder
public class TrackingHistory {
    private final LocalDateTime timestamp;
    private final String location;
    private final ShipmentStatus status;
    private final String description;
    private final String handler; // 처리자

    /**
     * 추적 이력 생성
     */
    public static TrackingHistory create(String location, ShipmentStatus status,
                                         String description, String handler) {
        return TrackingHistory.builder()
                .timestamp(LocalDateTime.now())
                .location(location)
                .status(status)
                .description(description)
                .handler(handler)
                .build();
    }

    /**
     * 간단한 추적 이력 생성
     */
    public static TrackingHistory createSimple(ShipmentStatus status, String description) {
        return create(null, status, description, null);
    }

    /**
     * 포맷된 메시지
     */
    public String getFormattedMessage() {
        StringBuilder sb = new StringBuilder();
        sb.append("[").append(timestamp).append("] ");

        if (location != null) {
            sb.append(location).append(" - ");
        }

        sb.append(status.getName());

        if (description != null) {
            sb.append(": ").append(description);
        }

        if (handler != null) {
            sb.append(" (").append(handler).append(")");
        }

        return sb.toString();
    }
}

