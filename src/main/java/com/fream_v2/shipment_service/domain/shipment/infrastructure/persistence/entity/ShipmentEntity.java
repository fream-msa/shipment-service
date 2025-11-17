package com.fream_v2.shipment_service.domain.shipment.infrastructure.persistence.entity;

import com.fream_v2.shipment_service.domain.shipment.domain.model.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import java.time.LocalDateTime;

/**
 * 배송 엔티티 (Infrastructure Layer)
 */
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table("shipments")
public class ShipmentEntity {
    @Id
    private Long id;
    private Long orderId;
    private String orderType;
    private Long sellerId;
    private Long buyerId;
    private Long productId;
    private String trackingNumber;
    private String courierCompany;
    private String status;
    private String method;

    // 발송인 정보
    private String senderName;
    private String senderPhone;
    private String senderPostalCode;
    private String senderAddress;
    private String senderDetailAddress;

    // 수령인 정보
    private String receiverName;
    private String receiverPhone;
    private String receiverPostalCode;
    private String receiverAddress;
    private String receiverDetailAddress;

    private String deliveryRequest;
    private Long shippingFee;
    private String trackingHistory; // JSON 배열로 저장
    private String metadata; // JSON 문자열로 저장
    private LocalDateTime shippedAt;
    private LocalDateTime estimatedDeliveryAt;
    private LocalDateTime deliveredAt;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    /**
     * 도메인 모델로 변환
     */
    public Shipment toDomain() {
        return Shipment.builder()
                .shipmentId(this.id)
                .orderId(this.orderId)
                .orderType(OrderType.valueOf(this.orderType))
                .sellerId(this.sellerId)
                .buyerId(this.buyerId)
                .productId(this.productId)
                .trackingNumber(this.trackingNumber)
                .courierCompany(this.courierCompany != null ?
                        CourierCompany.valueOf(this.courierCompany) : null)
                .status(ShipmentStatus.valueOf(this.status))
                .method(this.method != null ?
                        ShipmentMethod.valueOf(this.method) : null)
                .senderInfo(buildDeliveryInfo(
                        this.senderName, this.senderPhone,
                        this.senderPostalCode, this.senderAddress,
                        this.senderDetailAddress))
                .receiverInfo(buildDeliveryInfo(
                        this.receiverName, this.receiverPhone,
                        this.receiverPostalCode, this.receiverAddress,
                        this.receiverDetailAddress))
                .deliveryRequest(this.deliveryRequest)
                .shippingFee(this.shippingFee)
                .trackingHistory(parseTrackingHistory(this.trackingHistory))
                .metadata(parseMetadata(this.metadata))
                .shippedAt(this.shippedAt)
                .estimatedDeliveryAt(this.estimatedDeliveryAt)
                .deliveredAt(this.deliveredAt)
                .createdAt(this.createdAt)
                .updatedAt(this.updatedAt)
                .build();
    }

    /**
     * 도메인 모델로부터 엔티티 생성 (신규)
     */
    public static ShipmentEntity fromDomain(Shipment shipment) {
        return ShipmentEntity.builder()
                .orderId(shipment.getOrderId())
                .orderType(shipment.getOrderType().name())
                .sellerId(shipment.getSellerId())
                .buyerId(shipment.getBuyerId())
                .productId(shipment.getProductId())
                .trackingNumber(shipment.getTrackingNumber())
                .courierCompany(shipment.getCourierCompany() != null ?
                        shipment.getCourierCompany().name() : null)
                .status(shipment.getStatus().name())
                .method(shipment.getMethod() != null ?
                        shipment.getMethod().name() : null)
                .senderName(shipment.getSenderInfo() != null ?
                        shipment.getSenderInfo().getName() : null)
                .senderPhone(shipment.getSenderInfo() != null ?
                        shipment.getSenderInfo().getPhoneNumber() : null)
                .senderPostalCode(shipment.getSenderInfo() != null ?
                        shipment.getSenderInfo().getPostalCode() : null)
                .senderAddress(shipment.getSenderInfo() != null ?
                        shipment.getSenderInfo().getAddress() : null)
                .senderDetailAddress(shipment.getSenderInfo() != null ?
                        shipment.getSenderInfo().getDetailAddress() : null)
                .receiverName(shipment.getReceiverInfo() != null ?
                        shipment.getReceiverInfo().getName() : null)
                .receiverPhone(shipment.getReceiverInfo() != null ?
                        shipment.getReceiverInfo().getPhoneNumber() : null)
                .receiverPostalCode(shipment.getReceiverInfo() != null ?
                        shipment.getReceiverInfo().getPostalCode() : null)
                .receiverAddress(shipment.getReceiverInfo() != null ?
                        shipment.getReceiverInfo().getAddress() : null)
                .receiverDetailAddress(shipment.getReceiverInfo() != null ?
                        shipment.getReceiverInfo().getDetailAddress() : null)
                .deliveryRequest(shipment.getDeliveryRequest())
                .shippingFee(shipment.getShippingFee())
                .trackingHistory(toJsonArray(shipment.getTrackingHistory()))
                .metadata(toJsonString(shipment.getMetadata()))
                .shippedAt(shipment.getShippedAt())
                .estimatedDeliveryAt(shipment.getEstimatedDeliveryAt())
                .deliveredAt(shipment.getDeliveredAt())
                .createdAt(shipment.getCreatedAt())
                .updatedAt(shipment.getUpdatedAt())
                .build();
    }

    /**
     * 도메인 모델로부터 엔티티 업데이트 (기존 ID 포함)
     */
    public static ShipmentEntity updateFromDomain(Shipment shipment) {
        ShipmentEntity entity = fromDomain(shipment);
        return ShipmentEntity.builder()
                .id(shipment.getShipmentId())
                .orderId(entity.getOrderId())
                .orderType(entity.getOrderType())
                .sellerId(entity.getSellerId())
                .buyerId(entity.getBuyerId())
                .productId(entity.getProductId())
                .trackingNumber(entity.getTrackingNumber())
                .courierCompany(entity.getCourierCompany())
                .status(entity.getStatus())
                .method(entity.getMethod())
                .senderName(entity.getSenderName())
                .senderPhone(entity.getSenderPhone())
                .senderPostalCode(entity.getSenderPostalCode())
                .senderAddress(entity.getSenderAddress())
                .senderDetailAddress(entity.getSenderDetailAddress())
                .receiverName(entity.getReceiverName())
                .receiverPhone(entity.getReceiverPhone())
                .receiverPostalCode(entity.getReceiverPostalCode())
                .receiverAddress(entity.getReceiverAddress())
                .receiverDetailAddress(entity.getReceiverDetailAddress())
                .deliveryRequest(entity.getDeliveryRequest())
                .shippingFee(entity.getShippingFee())
                .trackingHistory(entity.getTrackingHistory())
                .metadata(entity.getMetadata())
                .shippedAt(entity.getShippedAt())
                .estimatedDeliveryAt(entity.getEstimatedDeliveryAt())
                .deliveredAt(entity.getDeliveredAt())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    // 헬퍼 메서드
    private static DeliveryInfo buildDeliveryInfo(String name, String phone,
                                                  String postalCode, String address,
                                                  String detailAddress) {
        if (name == null && phone == null && address == null) {
            return null;
        }
        return DeliveryInfo.create(name, phone, postalCode, address, detailAddress);
    }

    private static String toJsonArray(Object data) {
        // 실제 구현 시 ObjectMapper 사용
        return data != null ? data.toString() : null;
    }

    private static String toJsonString(Object data) {
        // 실제 구현 시 ObjectMapper 사용
        return data != null ? data.toString() : null;
    }

    private static java.util.List<TrackingHistory> parseTrackingHistory(String json) {
        // 실제 구현 시 ObjectMapper 사용
        return json != null ? new java.util.ArrayList<>() : null;
    }

    private static java.util.Map<String, Object> parseMetadata(String json) {
        // 실제 구현 시 ObjectMapper 사용
        return json != null ? new java.util.HashMap<>() : null;
    }
}
