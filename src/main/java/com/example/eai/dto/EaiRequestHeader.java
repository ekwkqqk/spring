package com.example.eai.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class EaiRequestHeader {

    @NotBlank
    @Size(max = 32)
    @JsonProperty("trnId")
    private String transactionId;

    @NotBlank
    @Size(max = 10)
    @JsonProperty("sndSysCd")
    private String senderSystemCode;

    @NotBlank
    @Size(max = 10)
    @JsonProperty("rcvSysCd")
    private String receiverSystemCode;

    @NotBlank
    @Pattern(regexp = "\\d{8}")
    @JsonProperty("trnDt")
    private String transactionDate;

    @NotBlank
    @Pattern(regexp = "\\d{6}")
    @JsonProperty("trnTm")
    private String transactionTime;

    @NotBlank
    @Size(max = 20)
    @JsonProperty("svcCd")
    private String serviceCode;

    @NotBlank
    @Pattern(regexp = "REQ")
    @JsonProperty("msgTy")
    private String messageType;

    public String getTransactionId() {
        return transactionId;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }

    public String getSenderSystemCode() {
        return senderSystemCode;
    }

    public void setSenderSystemCode(String senderSystemCode) {
        this.senderSystemCode = senderSystemCode;
    }

    public String getReceiverSystemCode() {
        return receiverSystemCode;
    }

    public void setReceiverSystemCode(String receiverSystemCode) {
        this.receiverSystemCode = receiverSystemCode;
    }

    public String getTransactionDate() {
        return transactionDate;
    }

    public void setTransactionDate(String transactionDate) {
        this.transactionDate = transactionDate;
    }

    public String getTransactionTime() {
        return transactionTime;
    }

    public void setTransactionTime(String transactionTime) {
        this.transactionTime = transactionTime;
    }

    public String getServiceCode() {
        return serviceCode;
    }

    public void setServiceCode(String serviceCode) {
        this.serviceCode = serviceCode;
    }

    public String getMessageType() {
        return messageType;
    }

    public void setMessageType(String messageType) {
        this.messageType = messageType;
    }
}
