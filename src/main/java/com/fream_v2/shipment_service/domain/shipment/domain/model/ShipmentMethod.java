package com.fream_v2.shipment_service.domain.shipment.domain.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 배송 방법 값 객체
 */
@Getter
@RequiredArgsConstructor
public enum ShipmentMethod {
    SAME_DAY("당일 배송", "당일 내 배송", 20000L),
    NEXT_DAY("익일 배송", "다음날 배송", 10000L),
    EXPRESS("빠른 배송", "2일 내 배송", 5000L),
    STANDARD("일반 배송", "3일 내 배송", 3000L),
    ECONOMY("경제 배송", "5일 내 배송", 2500L),
    PICKUP("직접 수령", "직접 만나서 거래", 0L);

    private final String name;
    private final String description;
    private final Long baseFee;

    /**
     * 추가 요금 계산
     */
    public Long calculateAdditionalFee(String area) {
        // 도서산간 지역 추가 요금
        if (area != null && area.contains("도서")) {
            return this.baseFee + 3000L;
        }
        return 0L;
    }

    /**
     * 이용 가능 여부
     */
    public boolean isAvailable(String area) {
        // 당일/익일 배송은 특정 지역만 가능
        if (this == SAME_DAY || this == NEXT_DAY) {
            return area != null && (area.contains("서울") || area.contains("경기"));
        }
        return true;
    }
}

