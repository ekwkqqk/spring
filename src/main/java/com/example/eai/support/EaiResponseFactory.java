package com.example.eai.support;

import com.example.eai.common.EaiConstants;
import com.example.eai.common.EaiResultCode;
import com.example.eai.config.EaiProperties;
import com.example.eai.dto.EaiRequestHeader;
import com.example.eai.dto.EaiResponse;
import com.example.eai.dto.EaiResponseHeader;
import com.example.eai.exception.EaiException;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component
public class EaiResponseFactory {

    private static final DateTimeFormatter DATE_FORMAT = DateTimeFormatter.ofPattern("yyyyMMdd");
    private static final DateTimeFormatter TIME_FORMAT = DateTimeFormatter.ofPattern("HHmmss");

    private final EaiProperties eaiProperties;

    public EaiResponseFactory(EaiProperties eaiProperties) {
        this.eaiProperties = eaiProperties;
    }

    public void validateRequestHeader(EaiRequestHeader header) {
        if (!EaiConstants.MSG_TYPE_REQUEST.equals(header.getMessageType())) {
            throw new EaiException(EaiResultCode.INVALID_HEADER, "msgTy는 REQ 이어야 합니다.");
        }

        if (!eaiProperties.getSystemCode().equals(header.getReceiverSystemCode())) {
            throw new EaiException(
                    EaiResultCode.INVALID_HEADER,
                    "수신 시스템 코드가 일치하지 않습니다. rcvSysCd=" + header.getReceiverSystemCode()
            );
        }

        if (!eaiProperties.getAllowedSenderSystems().contains(header.getSenderSystemCode())) {
            throw new EaiException(EaiResultCode.UNAUTHORIZED_SENDER);
        }
    }

    public <T> EaiResponse<T> success(EaiRequestHeader requestHeader, T body) {
        return buildResponse(requestHeader, EaiResultCode.SUCCESS, body);
    }

    public <T> EaiResponse<T> error(EaiRequestHeader requestHeader, EaiResultCode resultCode) {
        return buildResponse(requestHeader, resultCode, null);
    }

    public <T> EaiResponse<T> error(EaiRequestHeader requestHeader, EaiResultCode resultCode, String message) {
        EaiResponse<T> response = buildResponse(requestHeader, resultCode, null);
        response.getHeader().setResultMessage(message);
        return response;
    }

    private <T> EaiResponse<T> buildResponse(EaiRequestHeader requestHeader, EaiResultCode resultCode, T body) {
        LocalDateTime now = LocalDateTime.now();

        EaiResponseHeader responseHeader = new EaiResponseHeader();
        responseHeader.setTransactionId(requestHeader.getTransactionId());
        responseHeader.setSenderSystemCode(eaiProperties.getSystemCode());
        responseHeader.setReceiverSystemCode(requestHeader.getSenderSystemCode());
        responseHeader.setTransactionDate(now.format(DATE_FORMAT));
        responseHeader.setTransactionTime(now.format(TIME_FORMAT));
        responseHeader.setServiceCode(requestHeader.getServiceCode());
        responseHeader.setMessageType(EaiConstants.MSG_TYPE_RESPONSE);
        responseHeader.setResultCode(resultCode.getCode());
        responseHeader.setResultMessage(resultCode.getMessage());

        EaiResponse<T> response = new EaiResponse<>();
        response.setHeader(responseHeader);
        response.setBody(body);
        return response;
    }
}
