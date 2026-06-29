package com.example.eai.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

public class EaiResponse<T> {

    @JsonProperty("header")
    private EaiResponseHeader header;

    @JsonProperty("body")
    private T body;

    public EaiResponseHeader getHeader() {
        return header;
    }

    public void setHeader(EaiResponseHeader header) {
        this.header = header;
    }

    public T getBody() {
        return body;
    }

    public void setBody(T body) {
        this.body = body;
    }
}
