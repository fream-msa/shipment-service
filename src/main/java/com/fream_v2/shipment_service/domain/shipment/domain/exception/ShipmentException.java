package com.fream_v2.shipment_service.domain.shipment.domain.exception;

import com.fream_v2.shipment_service.global.presentation.exception.ErrorCode;
import com.fream_v2.shipment_service.global.presentation.exception.GlobalException;

/**
 * 배송 도메인 예외
 */
public class ShipmentException extends GlobalException {

    public ShipmentException(ErrorCode errorCode) {
        super(errorCode);
    }

    public ShipmentException(ErrorCode errorCode, String message) {
        super(errorCode, message);
    }

    public ShipmentException(ErrorCode errorCode, Throwable cause) {
        super(errorCode, cause);
    }

    public ShipmentException(ErrorCode errorCode, String message, Throwable cause) {
        super(errorCode, message, cause);
    }

    // ===== 자주 사용되는 예외 생성 정적 팩토리 메서드 =====

    // 조회 관련
    public static ShipmentException notFound() {
        return new ShipmentException(ShipmentErrorCode.SHIPMENT_NOT_FOUND);
    }

    public static ShipmentException notFound(Long shipmentId) {
        return new ShipmentException(ShipmentErrorCode.SHIPMENT_ID_NOT_FOUND,
                String.format("배송 정보를 찾을 수 없습니다. ID: %d", shipmentId));
    }

    public static ShipmentException trackingNotFound(String trackingNumber) {
        return new ShipmentException(ShipmentErrorCode.TRACKING_NUMBER_NOT_FOUND,
                String.format("운송장 번호를 찾을 수 없습니다: %s", trackingNumber));
    }

    // 배송 등록 관련
    public static ShipmentException alreadyShipped(Long orderId) {
        return new ShipmentException(ShipmentErrorCode.ALREADY_SHIPPED,
                String.format("이미 배송이 시작되었습니다. 주문 ID: %d", orderId));
    }

    public static ShipmentException invalidAddress(String addressType) {
        return new ShipmentException(ShipmentErrorCode.INVALID_ADDRESS,
                String.format("유효하지 않은 %s 주소입니다.", addressType));
    }

    public static ShipmentException invalidCourierCompany(String company) {
        return new ShipmentException(ShipmentErrorCode.INVALID_COURIER_COMPANY,
                String.format("유효하지 않은 택배사입니다: %s", company));
    }

    public static ShipmentException duplicateTrackingNumber(String trackingNumber) {
        return new ShipmentException(ShipmentErrorCode.DUPLICATE_TRACKING_NUMBER,
                String.format("중복된 운송장 번호입니다: %s", trackingNumber));
    }

    public static ShipmentException paymentNotCompleted(Long orderId) {
        return new ShipmentException(ShipmentErrorCode.PAYMENT_NOT_COMPLETED,
                String.format("결제가 완료되지 않았습니다. 주문 ID: %d", orderId));
    }

    // 배송 상태 관련
    public static ShipmentException alreadyDelivered(Long shipmentId) {
        return new ShipmentException(ShipmentErrorCode.ALREADY_DELIVERED,
                String.format("이미 배송 완료되었습니다. 배송 ID: %d", shipmentId));
    }

    public static ShipmentException cannotUpdateStatus(Long shipmentId, String currentStatus) {
        return new ShipmentException(ShipmentErrorCode.CANNOT_UPDATE_STATUS,
                String.format("배송 상태를 변경할 수 없습니다. ID: %d, 현재 상태: %s",
                        shipmentId, currentStatus));
    }

    public static ShipmentException deliveryFailed(Long shipmentId, String reason) {
        return new ShipmentException(ShipmentErrorCode.DELIVERY_FAILED,
                String.format("배송에 실패했습니다. ID: %d, 사유: %s", shipmentId, reason));
    }

    // 배송 취소 관련
    public static ShipmentException cancelNotAllowed(Long shipmentId, String reason) {
        return new ShipmentException(ShipmentErrorCode.CANCEL_NOT_ALLOWED,
                String.format("배송을 취소할 수 없습니다. ID: %d, 사유: %s", shipmentId, reason));
    }

    public static ShipmentException cancelAfterPickup(Long shipmentId) {
        return new ShipmentException(ShipmentErrorCode.CANCEL_AFTER_PICKUP,
                String.format("수거 완료 후에는 취소할 수 없습니다. 배송 ID: %d", shipmentId));
    }

    // 택배사 관련
    public static ShipmentException courierServiceError(String courierName) {
        return new ShipmentException(ShipmentErrorCode.COURIER_SERVICE_ERROR,
                String.format("택배사 서비스 오류가 발생했습니다: %s", courierName));
    }

    public static ShipmentException courierUnavailable(String courierName) {
        return new ShipmentException(ShipmentErrorCode.COURIER_UNAVAILABLE,
                String.format("택배사 서비스를 사용할 수 없습니다: %s", courierName));
    }

    // 배송비 관련
    public static ShipmentException invalidShippingFee(Long fee) {
        return new ShipmentException(ShipmentErrorCode.INVALID_SHIPPING_FEE,
                String.format("유효하지 않은 배송비입니다: %d원", fee));
    }

    public static ShipmentException shippingFeeNotPaid(Long orderId) {
        return new ShipmentException(ShipmentErrorCode.SHIPPING_FEE_NOT_PAID,
                String.format("배송비가 결제되지 않았습니다. 주문 ID: %d", orderId));
    }

    public static ShipmentException extraFeeRequired(Long amount, String reason) {
        return new ShipmentException(ShipmentErrorCode.EXTRA_FEE_REQUIRED,
                String.format("추가 배송비가 필요합니다. 금액: %d원, 사유: %s", amount, reason));
    }

    // 배송 방법 관련
    public static ShipmentException invalidMethod(String method) {
        return new ShipmentException(ShipmentErrorCode.INVALID_SHIPMENT_METHOD,
                String.format("유효하지 않은 배송 방법입니다: %s", method));
    }

    public static ShipmentException expressNotAvailable(String area) {
        return new ShipmentException(ShipmentErrorCode.EXPRESS_NOT_AVAILABLE,
                String.format("빠른 배송이 불가능한 지역입니다: %s", area));
    }

    // 배송 주소 관련
    public static ShipmentException invalidPostalCode(String postalCode) {
        return new ShipmentException(ShipmentErrorCode.INVALID_POSTAL_CODE,
                String.format("유효하지 않은 우편번호입니다: %s", postalCode));
    }

    public static ShipmentException deliveryAreaRestricted(String area) {
        return new ShipmentException(ShipmentErrorCode.DELIVERY_AREA_RESTRICTED,
                String.format("배송 불가 지역입니다: %s", area));
    }

    public static ShipmentException islandAreaExtraFee(String area, Long extraFee) {
        return new ShipmentException(ShipmentErrorCode.ISLAND_AREA_EXTRA_FEE,
                String.format("도서 지역은 추가 배송비가 발생합니다. 지역: %s, 추가비: %d원",
                        area, extraFee));
    }

    // 배송 추적 관련
    public static ShipmentException trackingNotAvailable(String trackingNumber) {
        return new ShipmentException(ShipmentErrorCode.TRACKING_NOT_AVAILABLE,
                String.format("배송 추적이 불가능합니다. 운송장: %s", trackingNumber));
    }

    // 크기/무게 관련
    public static ShipmentException weightLimitExceeded(Double weight, Double limit) {
        return new ShipmentException(ShipmentErrorCode.WEIGHT_LIMIT_EXCEEDED,
                String.format("무게 제한을 초과했습니다. 현재: %.2fkg, 제한: %.2fkg", weight, limit));
    }

    public static ShipmentException sizeLimitExceeded(String dimension) {
        return new ShipmentException(ShipmentErrorCode.SIZE_LIMIT_EXCEEDED,
                String.format("크기 제한을 초과했습니다: %s", dimension));
    }
}