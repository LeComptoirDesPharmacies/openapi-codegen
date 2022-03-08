package org.openapitools.api.exception;

import org.springframework.http.HttpStatus;

public class RestException extends RuntimeException {
    private HttpStatus status;

    private Object restError;

    public RestException(HttpStatus status) {
        this.status = status;
        this.restError = null;
    }

    public RestException(HttpStatus status, Object restError) {
        this.status = status;
        this.restError = restError;
    }

    public HttpStatus getStatus() {
        return status;
    }

    public void setStatus(HttpStatus status) {
        this.status = status;
    }

    public Object getRestError() {
        return restError;
    }

    public void setRestError(Object error) {
        this.restError = error;
    }
}
