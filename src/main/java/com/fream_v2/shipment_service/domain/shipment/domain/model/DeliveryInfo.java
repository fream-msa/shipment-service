package com.fream_v2.shipment_service.domain.shipment.domain.model;

import lombok.Builder;
import lombok.Getter;

/**
 * 배송 정보 값 객체
 */
@Getter
@Builder
public class DeliveryInfo {
    private final String name;
    private final String phoneNumber;
    private final String postalCode;
    private final String address;
    private final String detailAddress;

    /**
     * 전체 주소 조합
     */
    public String getFullAddress() {
        StringBuilder sb = new StringBuilder();
        if (postalCode != null) {
            sb.append("[").append(postalCode).append("] ");
        }
        if (address != null) {
            sb.append(address);
        }
        if (detailAddress != null) {
            sb.append(" ").append(detailAddress);
        }
        return sb.toString();
    }

    /**
     * 마스킹된 연락처
     */
    public String getMaskedPhoneNumber() {
        if (phoneNumber == null || phoneNumber.length() < 8) {
            return "****";
        }
        return phoneNumber.substring(0, 3) + "****" + phoneNumber.substring(phoneNumber.length() - 4);
    }

    /**
     * 도서산간 지역 여부
     */
    public boolean isRemoteArea() {
        if (address == null) return false;

        String[] remoteKeywords = {"도서", "산간", "제주", "울릉", "백령", "대청", "소청"};
        for (String keyword : remoteKeywords) {
            if (address.contains(keyword)) {
                return true;
            }
        }
        return false;
    }

    /**
     * 배송 정보 생성
     */
    public static DeliveryInfo create(String name, String phoneNumber,
                                      String postalCode, String address,
                                      String detailAddress) {
        return DeliveryInfo.builder()
                .name(name)
                .phoneNumber(phoneNumber)
                .postalCode(postalCode)
                .address(address)
                .detailAddress(detailAddress)
                .build();
    }
}
