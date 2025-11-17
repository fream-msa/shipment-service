package com.fream_v2.shipment_service.domain.shipment.domain.exception;

import com.fream_v2.shipment_service.global.presentation.exception.ErrorCode;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * 배송 도메인 에러 코드
 */
@Getter
@RequiredArgsConstructor
public enum ShipmentErrorCode implements ErrorCode {

    // ===== 배송 조회 관련 (SHIP_001 ~ SHIP_099) =====
    SHIPMENT_NOT_FOUND("SHIP_001", "배송 정보를 찾을 수 없습니다.", 404),
    SHIPMENT_ID_NOT_FOUND("SHIP_002", "해당 ID의 배송 정보를 찾을 수 없습니다.", 404),
    TRACKING_NUMBER_NOT_FOUND("SHIP_003", "운송장 번호를 찾을 수 없습니다.", 404),
    SHIPMENT_DATA_CORRUPTED("SHIP_004", "배송 데이터가 손상되었습니다.", 500),
    ORDER_SHIPMENT_NOT_FOUND("SHIP_005", "주문의 배송 정보를 찾을 수 없습니다.", 404),

    // ===== 배송 등록 관련 (SHIP_100 ~ SHIP_199) =====
    SHIPMENT_CREATION_FAILED("SHIP_100", "배송 등록에 실패했습니다.", 500),
    ALREADY_SHIPPED("SHIP_101", "이미 배송이 시작되었습니다.", 409),
    INVALID_ADDRESS("SHIP_102", "유효하지 않은 주소입니다.", 400),
    SENDER_ADDRESS_MISSING("SHIP_103", "발송지 주소가 누락되었습니다.", 400),
    RECEIVER_ADDRESS_MISSING("SHIP_104", "수령지 주소가 누락되었습니다.", 400),
    INVALID_COURIER_COMPANY("SHIP_105", "유효하지 않은 택배사입니다.", 400),
    INVALID_TRACKING_NUMBER("SHIP_106", "유효하지 않은 운송장 번호입니다.", 400),
    DUPLICATE_TRACKING_NUMBER("SHIP_107", "중복된 운송장 번호입니다.", 409),
    SHIPMENT_NOT_ALLOWED("SHIP_108", "배송이 허용되지 않습니다.", 403),
    PAYMENT_NOT_COMPLETED("SHIP_109", "결제가 완료되지 않았습니다.", 400),

    // ===== 배송 상태 관련 (SHIP_200 ~ SHIP_299) =====
    INVALID_SHIPMENT_STATUS("SHIP_200", "유효하지 않은 배송 상태입니다.", 400),
    ALREADY_DELIVERED("SHIP_201", "이미 배송 완료되었습니다.", 409),
    ALREADY_CANCELLED("SHIP_202", "이미 취소된 배송입니다.", 409),
    CANNOT_UPDATE_STATUS("SHIP_203", "배송 상태를 변경할 수 없습니다.", 400),
    SHIPMENT_IN_PROGRESS("SHIP_204", "배송이 진행 중입니다.", 409),
    SHIPMENT_NOT_STARTED("SHIP_205", "배송이 시작되지 않았습니다.", 400),
    DELIVERY_FAILED("SHIP_206", "배송에 실패했습니다.", 500),
    RETURN_IN_PROGRESS("SHIP_207", "반송 처리 중입니다.", 409),

    // ===== 배송 취소 관련 (SHIP_300 ~ SHIP_399) =====
    CANCEL_NOT_ALLOWED("SHIP_300", "배송을 취소할 수 없습니다.", 400),
    CANCEL_AFTER_PICKUP("SHIP_301", "수거 완료 후에는 취소할 수 없습니다.", 400),
    CANCEL_AFTER_DISPATCH("SHIP_302", "배송 출발 후에는 취소할 수 없습니다.", 400),
    CANCELLATION_FAILED("SHIP_303", "배송 취소에 실패했습니다.", 500),
    RETURN_REQUEST_FAILED("SHIP_304", "반송 요청에 실패했습니다.", 500),

    // ===== 택배사 관련 (SHIP_400 ~ SHIP_449) =====
    COURIER_SERVICE_ERROR("SHIP_400", "택배사 서비스 오류가 발생했습니다.", 502),
    COURIER_API_ERROR("SHIP_401", "택배사 API 연동 오류가 발생했습니다.", 502),
    COURIER_AUTHENTICATION_FAILED("SHIP_402", "택배사 인증에 실패했습니다.", 401),
    COURIER_UNAVAILABLE("SHIP_403", "택배사 서비스를 사용할 수 없습니다.", 503),
    TRACKING_UPDATE_FAILED("SHIP_404", "배송 추적 업데이트에 실패했습니다.", 500),
    INVALID_COURIER_RESPONSE("SHIP_405", "택배사 응답이 유효하지 않습니다.", 502),

    // ===== 배송비 관련 (SHIP_450 ~ SHIP_499) =====
    INVALID_SHIPPING_FEE("SHIP_450", "유효하지 않은 배송비입니다.", 400),
    SHIPPING_FEE_NOT_PAID("SHIP_451", "배송비가 결제되지 않았습니다.", 402),
    FEE_CALCULATION_ERROR("SHIP_452", "배송비 계산 오류가 발생했습니다.", 500),
    EXTRA_FEE_REQUIRED("SHIP_453", "추가 배송비가 필요합니다.", 402),

    // ===== 배송 방법 관련 (SHIP_500 ~ SHIP_599) =====
    INVALID_SHIPMENT_METHOD("SHIP_500", "유효하지 않은 배송 방법입니다.", 400),
    METHOD_NOT_AVAILABLE("SHIP_501", "해당 배송 방법을 사용할 수 없습니다.", 400),
    EXPRESS_NOT_AVAILABLE("SHIP_502", "빠른 배송이 불가능한 지역입니다.", 400),
    PICKUP_NOT_AVAILABLE("SHIP_503", "픽업이 불가능한 상품입니다.", 400),

    // ===== 배송 주소 관련 (SHIP_600 ~ SHIP_699) =====
    INVALID_POSTAL_CODE("SHIP_600", "유효하지 않은 우편번호입니다.", 400),
    DELIVERY_AREA_RESTRICTED("SHIP_601", "배송 불가 지역입니다.", 400),
    ADDRESS_VERIFICATION_FAILED("SHIP_602", "주소 확인에 실패했습니다.", 400),
    ISLAND_AREA_EXTRA_FEE("SHIP_603", "도서 지역은 추가 배송비가 발생합니다.", 400),
    INTERNATIONAL_SHIPPING_NOT_SUPPORTED("SHIP_604", "국제 배송은 지원하지 않습니다.", 400),

    // ===== 배송 추적 관련 (SHIP_700 ~ SHIP_799) =====
    TRACKING_NOT_AVAILABLE("SHIP_700", "배송 추적이 불가능합니다.", 400),
    TRACKING_INFO_DELAYED("SHIP_701", "배송 추적 정보가 지연되고 있습니다.", 503),
    INVALID_TRACKING_STATUS("SHIP_702", "유효하지 않은 추적 상태입니다.", 400),
    TRACKING_HISTORY_NOT_FOUND("SHIP_703", "배송 추적 이력을 찾을 수 없습니다.", 404),

    // ===== 배송 알림 관련 (SHIP_800 ~ SHIP_849) =====
    NOTIFICATION_SEND_FAILED("SHIP_800", "배송 알림 발송에 실패했습니다.", 500),
    RECEIVER_CONTACT_MISSING("SHIP_801", "수령인 연락처가 없습니다.", 400),
    SMS_NOTIFICATION_FAILED("SHIP_802", "SMS 알림 발송에 실패했습니다.", 500),

    // ===== 검증 관련 (SHIP_850 ~ SHIP_899) =====
    SHIPMENT_DATA_INVALID("SHIP_850", "배송 데이터가 유효하지 않습니다.", 400),
    REQUIRED_FIELD_MISSING("SHIP_851", "필수 입력 항목이 누락되었습니다.", 400),
    INVALID_PHONE_FORMAT("SHIP_852", "유효하지 않은 전화번호 형식입니다.", 400),
    INVALID_DELIVERY_REQUEST("SHIP_853", "유효하지 않은 배송 요청사항입니다.", 400),
    WEIGHT_LIMIT_EXCEEDED("SHIP_854", "무게 제한을 초과했습니다.", 400),
    SIZE_LIMIT_EXCEEDED("SHIP_855", "크기 제한을 초과했습니다.", 400);

    private final String code;
    private final String message;
    private final int status;
}