package com.example.eai.controller;

import com.example.eai.common.EaiResultCode;
import com.example.eai.dto.EaiRequest;
import com.example.eai.dto.EaiResponse;
import com.example.eai.dto.sample.CustomerInquiryRequest;
import com.example.eai.dto.sample.CustomerInquiryResponse;
import com.example.eai.exception.EaiException;
import com.example.eai.service.CustomerInquiryService;
import com.example.eai.support.EaiResponseFactory;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/eai/v1")
public class EaiCustomerController {

    private static final String CUSTOMER_INQUIRY_SERVICE_CODE = "CRM001001";

    private final CustomerInquiryService customerInquiryService;
    private final EaiResponseFactory eaiResponseFactory;

    public EaiCustomerController(
            CustomerInquiryService customerInquiryService,
            EaiResponseFactory eaiResponseFactory
    ) {
        this.customerInquiryService = customerInquiryService;
        this.eaiResponseFactory = eaiResponseFactory;
    }

    /**
     * EAI 고객조회 I/F
     * POST /eai/v1/customer/inquiry
     */
    @PostMapping("/customer/inquiry")
    public ResponseEntity<EaiResponse<CustomerInquiryResponse>> inquireCustomer(
            @Valid @RequestBody EaiRequest<CustomerInquiryRequest> request
    ) {
        eaiResponseFactory.validateRequestHeader(request.getHeader());

        if (!CUSTOMER_INQUIRY_SERVICE_CODE.equals(request.getHeader().getServiceCode())) {
            return ResponseEntity.ok(eaiResponseFactory.error(
                    request.getHeader(),
                    EaiResultCode.INVALID_HEADER,
                    "svcCd가 올바르지 않습니다. 기대값=" + CUSTOMER_INQUIRY_SERVICE_CODE
            ));
        }

        try {
            CustomerInquiryResponse body = customerInquiryService.inquire(request.getBody());
            return ResponseEntity.ok(eaiResponseFactory.success(request.getHeader(), body));
        } catch (EaiException exception) {
            return ResponseEntity.ok(eaiResponseFactory.error(
                    request.getHeader(),
                    exception.getResultCode(),
                    exception.getMessage()
            ));
        }
    }
}
