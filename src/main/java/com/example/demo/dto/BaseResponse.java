package com.example.demo.dto;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class BaseResponse<T> {
    Boolean success;
    T data;
    ErrorDTO error;

    public BaseResponse(T data) {
        this.success = true;
        this.data = data;
    }

    public BaseResponse(ErrorDTO error) {
        this.success = false;
        this.error = error;
    }

    public BaseResponse<T> ok(T data) {
        this.success = true;
        this.data = data;
        return this;
    }

    public BaseResponse<T> error(ErrorDTO error) {
        this.success = false;
        this.error = error;
        return this;
    }

    public Boolean getSuccess() {
        return success;
    }

    public void setSuccess(Boolean success) {
        this.success = success;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public ErrorDTO getError() {
        return error;
    }

    public void setError(ErrorDTO error) {
        this.error = error;
    }

    @Override
    public String toString() {
        return "BaseResponse{" +
                "success=" + success +
                ", data=" + data +
                ", error=" + error +
                '}';
    }
}