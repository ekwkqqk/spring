package com.example.eai.exception;

import com.example.eai.common.EaiResultCode;

public class EaiException extends RuntimeException {

    private final EaiResultCode resultCode;

    public EaiException(EaiResultCode resultCode) {
        super(resultCode.getMessage());
        this.resultCode = resultCode;
    }

    public EaiException(EaiResultCode resultCode, String message) {
        super(message);
        this.resultCode = resultCode;
    }

    public EaiResultCode getResultCode() {
        return resultCode;
    }
}
