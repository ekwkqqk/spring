package com.example.eai.dto.sample;

import com.fasterxml.jackson.annotation.JsonProperty;

public class CustomerInquiryResponse {

    @JsonProperty("custNo")
    private String customerNumber;

    @JsonProperty("custNm")
    private String customerName;

    @JsonProperty("custStatCd")
    private String customerStatusCode;

    public CustomerInquiryResponse() {
    }

    public CustomerInquiryResponse(String customerNumber, String customerName, String customerStatusCode) {
        this.customerNumber = customerNumber;
        this.customerName = customerName;
        this.customerStatusCode = customerStatusCode;
    }

    public String getCustomerNumber() {
        return customerNumber;
    }

    public void setCustomerNumber(String customerNumber) {
        this.customerNumber = customerNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public String getCustomerStatusCode() {
        return customerStatusCode;
    }

    public void setCustomerStatusCode(String customerStatusCode) {
        this.customerStatusCode = customerStatusCode;
    }
}
