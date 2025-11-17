package com.fream_v2.shipment_service.domain.shipment.domain.model;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 배송 상태 값 객체
 */
@Getter
@RequiredArgsConstructor
public enum ShipmentStatus {
    PREPARING("발송 준비", "상품 포장 및 발송 준비 중", 1),
    READY_TO_SHIP("발송 대기", "택배사 수거 대기 중", 2),
    PICKED_UP("수거 완료", "택배사가 상품을 수거함", 3),
    SHIPPED("발송 완료", "상품이 발송되었음", 4),
    IN_TRANSIT("배송 중", "배송이 진행 중", 5),
    OUT_FOR_DELIVERY("배송 출발", "최종 배송지로 출발", 6),
    DELIVERED("배송 완료", "수령인에게 전달 완료", 7),
    FAILED("배송 실패", "배송에 실패함", 8),
    RETURNED("반송", "발송인에게 반송됨", 9),
    CANCELLED("배송 취소", "배송이 취소됨", 10);

    private final String name;
    private final String description;
    private final int sequence;

    /**
     * 다음 상태로 전환 가능 여부
     */
    public boolean canTransitionTo(ShipmentStatus nextStatus) {
        // 취소는 배송 전에만 가능
        if (nextStatus == CANCELLED) {
            return this == PREPARING || this == READY_TO_SHIP;
        }

        // 반송은 배송 실패 후에만 가능
        if (nextStatus == RETURNED) {
            return this == FAILED;
        }

        // 정상 플로우는 순차적으로만 진행
        return nextStatus.sequence == this.sequence + 1;
    }

    /**
     * 최종 상태 여부
     */
    public boolean isFinal() {
        return this == DELIVERED || this == RETURNED || this == CANCELLED;
    }

    /**
     * 진행 중 상태 여부
     */
    public boolean isInProgress() {
        return this == SHIPPED || this == IN_TRANSIT || this == OUT_FOR_DELIVERY;
    }
}
