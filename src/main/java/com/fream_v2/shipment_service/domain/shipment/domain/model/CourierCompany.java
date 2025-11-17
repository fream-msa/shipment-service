package com.fream_v2.shipment_service.domain.shipment.domain.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 택배사 값 객체
 */
@Getter
@RequiredArgsConstructor
public enum CourierCompany {
    CJ_LOGISTICS("CJ대한통운", "1588-1255", "https://www.cjlogistics.com", true),
    HANJIN("한진택배", "1588-0011", "https://www.hanjin.co.kr", true),
    LOTTE("롯데택배", "1588-2121", "https://www.lotteglogis.com", true),
    POST_OFFICE("우체국택배", "1588-1300", "https://service.epost.go.kr", true),
    GS_PARCEL("GS편의점택배", "1577-1287", "https://www.gsparcel.com", false),
    CU_PARCEL("CU편의점택배", "1577-1287", "https://www.cuparcel.com", false),
    DIRECT("직접전달", null, null, false);

    private final String name;
    private final String customerService;
    private final String trackingUrl;
    private final boolean supportsApi;

    /**
     * 추적 URL 생성
     */
    public String generateTrackingUrl(String trackingNumber) {
        if (this.trackingUrl == null || trackingNumber == null) {
            return null;
        }

        return switch (this) {
            case CJ_LOGISTICS -> this.trackingUrl + "/tracking?number=" + trackingNumber;
            case HANJIN -> this.trackingUrl + "/track/" + trackingNumber;
            case LOTTE -> this.trackingUrl + "/tracking/" + trackingNumber;
            case POST_OFFICE -> this.trackingUrl + "/trace.RetrieveDomRigiTraceList.comm?sid1=" + trackingNumber;
            default -> this.trackingUrl;
        };
    }

    /**
     * API 지원 여부
     */
    public boolean hasApiSupport() {
        return this.supportsApi;
    }

    /**
     * 편의점 택배 여부
     */
    public boolean isConvenienceStore() {
        return this == GS_PARCEL || this == CU_PARCEL;
    }
}
