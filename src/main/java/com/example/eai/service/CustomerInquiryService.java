package com.example.eai.service;

import com.example.eai.common.EaiResultCode;
import com.example.eai.dto.sample.CustomerInquiryRequest;
import com.example.eai.dto.sample.CustomerInquiryResponse;
import com.example.eai.exception.EaiException;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class CustomerInquiryService {

    private static final Map<String, CustomerInquiryResponse> SAMPLE_CUSTOMERS = Map.of(
            "C00001", new CustomerInquiryResponse("C00001", "홍길동", "01"),
            "C00002", new CustomerInquiryResponse("C00002", "김영희", "01"),
            "C00003", new CustomerInquiryResponse("C00003", "이철수", "02")
    );

    public CustomerInquiryResponse inquire(CustomerInquiryRequest request) {
        CustomerInquiryResponse customer = SAMPLE_CUSTOMERS.get(request.getCustomerNumber());
        if (customer == null) {
            throw new EaiException(EaiResultCode.NOT_FOUND, "고객번호를 찾을 수 없습니다.");
        }
        return customer;
    }
}
