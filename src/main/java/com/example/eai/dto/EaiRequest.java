package com.example.eai.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public class EaiRequest<T> {

    @Valid
    @NotNull
    @JsonProperty("header")
    private EaiRequestHeader header;

    @Valid
    @NotNull
    @JsonProperty("body")
    private T body;

    public EaiRequestHeader getHeader() {
        return header;
    }

    public void setHeader(EaiRequestHeader header) {
        this.header = header;
    }

    public T getBody() {
        return body;
    }

    public void setBody(T body) {
        this.body = body;
    }
}
