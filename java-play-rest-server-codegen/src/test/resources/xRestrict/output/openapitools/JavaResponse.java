package openapitools;

import play.mvc.Http;

public class JavaResponse<T> {

    private final int status;

    private final T content;

    public JavaResponse(int status) {
        this.status = status;
        this.content = null;
    }

    public JavaResponse(int status, T content) {
        this.status = status;
        this.content = content;
    }

    public int getStatus() {
        return status;
    }

    public T getContent() {
        return content;
    }
}