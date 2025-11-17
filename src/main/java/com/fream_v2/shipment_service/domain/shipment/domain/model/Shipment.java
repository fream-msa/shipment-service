package com.fream_v2.shipment_service.domain.shipment.domain.model;

import lombok.Builder;
import lombok.Getter;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

/**
 * 배송 도메인 모델 (순수 도메인)
 */
@Getter
@Builder
public class Shipment {
    private final Long shipmentId;
    private final Long orderId;
    private final OrderType orderType;
    private final Long sellerId;
    private final Long buyerId;
    private final Long productId;
    private final String trackingNumber;
    private final CourierCompany courierCompany;
    private final ShipmentStatus status;
    private final ShipmentMethod method;
    private final DeliveryInfo senderInfo;
    private final DeliveryInfo receiverInfo;
    private final String deliveryRequest;
    private final Long shippingFee;
    private final List<TrackingHistory> trackingHistory;
    private final Map<String, Object> metadata;
    private final LocalDateTime shippedAt;
    private final LocalDateTime estimatedDeliveryAt;
    private final LocalDateTime deliveredAt;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;

    /**
     * 배송 생성
     */
    public static Shipment createShipment(Long orderId, OrderType orderType,
                                          Long sellerId, Long buyerId, Long productId,
                                          DeliveryInfo senderInfo, DeliveryInfo receiverInfo,
                                          ShipmentMethod method, Long shippingFee) {
        return Shipment.builder()
                .orderId(orderId)
                .orderType(orderType)
                .sellerId(sellerId)
                .buyerId(buyerId)
                .productId(productId)
                .senderInfo(senderInfo)
                .receiverInfo(receiverInfo)
                .method(method)
                .shippingFee(shippingFee)
                .status(ShipmentStatus.PREPARING)
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .build();
    }

    /**
     * 운송장 번호 등록
     */
    public Shipment registerTracking(String trackingNumber, CourierCompany courierCompany) {
        return Shipment.builder()
                .shipmentId(this.shipmentId)
                .orderId(this.orderId)
                .orderType(this.orderType)
                .sellerId(this.sellerId)
                .buyerId(this.buyerId)
                .productId(this.productId)
                .trackingNumber(trackingNumber)
                .courierCompany(courierCompany)
                .status(ShipmentStatus.READY_TO_SHIP)
                .method(this.method)
                .senderInfo(this.senderInfo)
                .receiverInfo(this.receiverInfo)
                .deliveryRequest(this.deliveryRequest)
                .shippingFee(this.shippingFee)
                .trackingHistory(this.trackingHistory)
                .metadata(this.metadata)
                .shippedAt(null)
                .estimatedDeliveryAt(calculateEstimatedDelivery())
                .deliveredAt(null)
                .createdAt(this.createdAt)
                .updatedAt(LocalDateTime.now())
                .build();
    }

    /**
     * 발송 시작
     */
    public Shipment startShipment() {
        return Shipment.builder()
                .shipmentId(this.shipmentId)
                .orderId(this.orderId)
                .orderType(this.orderType)
                .sellerId(this.sellerId)
                .buyerId(this.buyerId)
                .productId(this.productId)
                .trackingNumber(this.trackingNumber)
                .courierCompany(this.courierCompany)
                .status(ShipmentStatus.SHIPPED)
                .method(this.method)
                .senderInfo(this.senderInfo)
                .receiverInfo(this.receiverInfo)
                .deliveryRequest(this.deliveryRequest)
                .shippingFee(this.shippingFee)
                .trackingHistory(this.trackingHistory)
                .metadata(this.metadata)
                .shippedAt(LocalDateTime.now())
                .estimatedDeliveryAt(this.estimatedDeliveryAt)
                .deliveredAt(null)
                .createdAt(this.createdAt)
                .updatedAt(LocalDateTime.now())
                .build();
    }

    /**
     * 배송 완료
     */
    public Shipment completeDelivery() {
        return Shipment.builder()
                .shipmentId(this.shipmentId)
                .orderId(this.orderId)
                .orderType(this.orderType)
                .sellerId(this.sellerId)
                .buyerId(this.buyerId)
                .productId(this.productId)
                .trackingNumber(this.trackingNumber)
                .courierCompany(this.courierCompany)
                .status(ShipmentStatus.DELIVERED)
                .method(this.method)
                .senderInfo(this.senderInfo)
                .receiverInfo(this.receiverInfo)
                .deliveryRequest(this.deliveryRequest)
                .shippingFee(this.shippingFee)
                .trackingHistory(this.trackingHistory)
                .metadata(this.metadata)
                .shippedAt(this.shippedAt)
                .estimatedDeliveryAt(this.estimatedDeliveryAt)
                .deliveredAt(LocalDateTime.now())
                .createdAt(this.createdAt)
                .updatedAt(LocalDateTime.now())
                .build();
    }

    /**
     * 배송 상태 변경
     */
    public Shipment changeStatus(ShipmentStatus newStatus) {
        return Shipment.builder()
                .shipmentId(this.shipmentId)
                .orderId(this.orderId)
                .orderType(this.orderType)
                .sellerId(this.sellerId)
                .buyerId(this.buyerId)
                .productId(this.productId)
                .trackingNumber(this.trackingNumber)
                .courierCompany(this.courierCompany)
                .status(newStatus)
                .method(this.method)
                .senderInfo(this.senderInfo)
                .receiverInfo(this.receiverInfo)
                .deliveryRequest(this.deliveryRequest)
                .shippingFee(this.shippingFee)
                .trackingHistory(this.trackingHistory)
                .metadata(this.metadata)
                .shippedAt(this.shippedAt)
                .estimatedDeliveryAt(this.estimatedDeliveryAt)
                .deliveredAt(this.deliveredAt)
                .createdAt(this.createdAt)
                .updatedAt(LocalDateTime.now())
                .build();
    }

    /**
     * 추적 이력 추가
     */
    public Shipment addTrackingHistory(TrackingHistory history) {
        List<TrackingHistory> newHistory = new java.util.ArrayList<>(
                this.trackingHistory != null ? this.trackingHistory : List.of()
        );
        newHistory.add(history);

        return Shipment.builder()
                .shipmentId(this.shipmentId)
                .orderId(this.orderId)
                .orderType(this.orderType)
                .sellerId(this.sellerId)
                .buyerId(this.buyerId)
                .productId(this.productId)
                .trackingNumber(this.trackingNumber)
                .courierCompany(this.courierCompany)
                .status(this.status)
                .method(this.method)
                .senderInfo(this.senderInfo)
                .receiverInfo(this.receiverInfo)
                .deliveryRequest(this.deliveryRequest)
                .shippingFee(this.shippingFee)
                .trackingHistory(newHistory)
                .metadata(this.metadata)
                .shippedAt(this.shippedAt)
                .estimatedDeliveryAt(this.estimatedDeliveryAt)
                .deliveredAt(this.deliveredAt)
                .createdAt(this.createdAt)
                .updatedAt(LocalDateTime.now())
                .build();
    }

    /**
     * 예상 배송일 계산
     */
    private LocalDateTime calculateEstimatedDelivery() {
        if (this.method == null) return LocalDateTime.now().plusDays(3);

        return switch (this.method) {
            case SAME_DAY -> LocalDateTime.now().plusHours(6);
            case NEXT_DAY -> LocalDateTime.now().plusDays(1);
            case EXPRESS -> LocalDateTime.now().plusDays(2);
            case STANDARD -> LocalDateTime.now().plusDays(3);
            case ECONOMY -> LocalDateTime.now().plusDays(5);
            case PICKUP -> LocalDateTime.now().plusDays(1);
        };
    }

    /**
     * 배송 가능 여부
     */
    public boolean isShippable() {
        return this.status == ShipmentStatus.PREPARING ||
                this.status == ShipmentStatus.READY_TO_SHIP;
    }

    /**
     * 배송 중 여부
     */
    public boolean isInDelivery() {
        return this.status == ShipmentStatus.SHIPPED ||
                this.status == ShipmentStatus.IN_TRANSIT ||
                this.status == ShipmentStatus.OUT_FOR_DELIVERY;
    }

    /**
     * 취소 가능 여부
     */
    public boolean isCancellable() {
        return this.status == ShipmentStatus.PREPARING ||
                this.status == ShipmentStatus.READY_TO_SHIP;
    }
}