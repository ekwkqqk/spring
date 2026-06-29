package com.example.eai.common;

public enum EaiResultCode {

    SUCCESS("0000", "정상 처리되었습니다."),
    INVALID_REQUEST("E001", "요청 데이터가 올바르지 않습니다."),
    INVALID_HEADER("E002", "EAI 헤더 정보가 올바르지 않습니다."),
    UNAUTHORIZED_SENDER("E003", "허용되지 않은 송신 시스템입니다."),
    NOT_FOUND("E004", "요청한 데이터를 찾을 수 없습니다."),
    INTERNAL_ERROR("E999", "시스템 오류가 발생했습니다.");

    private final String code;
    private final String message;

    EaiResultCode(String code, String message) {
        this.code = code;
        this.message = message;
    }

    public String getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
