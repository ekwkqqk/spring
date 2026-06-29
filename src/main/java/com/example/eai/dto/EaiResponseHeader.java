package com.example.eai.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class EaiResponseHeader {

    @JsonProperty("trnId")
    private String transactionId;

    @JsonProperty("sndSysCd")
    private String senderSystemCode;

    @JsonProperty("rcvSysCd")
    private String receiverSystemCode;

    @JsonProperty("trnDt")
    private String transactionDate;

    @JsonProperty("trnTm")
    private String transactionTime;

    @JsonProperty("svcCd")
    private String serviceCode;

    @JsonProperty("msgTy")
    private String messageType;

    @JsonProperty("rstCd")
    private String resultCode;

    @JsonProperty("rstMsg")
    private String resultMessage;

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

    public String getResultCode() {
        return resultCode;
    }

    public void setResultCode(String resultCode) {
        this.resultCode = resultCode;
    }

    public String getResultMessage() {
        return resultMessage;
    }

    public void setResultMessage(String resultMessage) {
        this.resultMessage = resultMessage;
    }
}
