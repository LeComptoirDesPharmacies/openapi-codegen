package openapitools;

public class RestException extends RuntimeException {
    private int status;

    private Object restError;

    public RestException(int status) {
        this.status = status;
        this.restError = null;
    }

    public RestException(int status, Object restError) {
        this.status = status;
        this.restError = restError;
    }

    public int getStatus() {
        return status;
    }

    public void setStatus(int status) {
        this.status = status;
    }

    public Object getRestError() {
        return restError;
    }

    public void setRestError(Object error) {
        this.restError = error;
    }

    public JavaResponse buildResponse()
    {
        return new JavaResponse(status, restError);
    }
}
