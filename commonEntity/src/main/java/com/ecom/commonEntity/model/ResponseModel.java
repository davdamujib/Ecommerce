package com.ecom.commonEntity.model;

import lombok.Data;
import org.springframework.http.HttpStatus;

@Data
public class ResponseModel {
    private int code;
    private String status;
    private Object data;
    private String message;

    public ResponseModel(HttpStatus status, Object data, String message){
        this.code = status.value();
        this.status = status.getReasonPhrase();
        this.data = data;
        this.message = message;
    }
}
