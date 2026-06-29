package com.example.eai.controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc
class EaiCustomerControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void inquireCustomer_success() throws Exception {
        String requestJson = """
                {
                  "header": {
                    "trnId": "20250629143000000001",
                    "sndSysCd": "CRM001",
                    "rcvSysCd": "EAI001",
                    "trnDt": "20250629",
                    "trnTm": "143000",
                    "svcCd": "CRM001001",
                    "msgTy": "REQ"
                  },
                  "body": {
                    "custNo": "C00001"
                  }
                }
                """;

        mockMvc.perform(post("/eai/v1/customer/inquiry")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.header.rstCd", is("0000")))
                .andExpect(jsonPath("$.header.msgTy", is("RES")))
                .andExpect(jsonPath("$.body.custNo", is("C00001")))
                .andExpect(jsonPath("$.body.custNm", is("홍길동")));
    }

    @Test
    void inquireCustomer_notFound() throws Exception {
        String requestJson = """
                {
                  "header": {
                    "trnId": "20250629143000000002",
                    "sndSysCd": "CRM001",
                    "rcvSysCd": "EAI001",
                    "trnDt": "20250629",
                    "trnTm": "143001",
                    "svcCd": "CRM001001",
                    "msgTy": "REQ"
                  },
                  "body": {
                    "custNo": "C99999"
                  }
                }
                """;

        mockMvc.perform(post("/eai/v1/customer/inquiry")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(requestJson))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.header.rstCd", is("E004")))
                .andExpect(jsonPath("$.body").doesNotExist());
    }
}
