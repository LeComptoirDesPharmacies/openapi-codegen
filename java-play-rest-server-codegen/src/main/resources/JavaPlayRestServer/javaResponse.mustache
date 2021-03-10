package openapitools;

import play.mvc.Http;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class JavaResponse<T> {

    private final int status;

    private final T content;

    private String contentType;

    private Map<String, String> headers;

    public JavaResponse(int status) {
        this.status = status;
        this.content = null;
        this.contentType = null;
        this.headers = new HashMap<>();
    }

    public JavaResponse(int status, T content) {
        this.status = status;
        this.content = content;
        this.contentType = "application/json"; // Default content type
        this.headers = new HashMap<>();
    }

    public int getStatus() {
        return status;
    }

    public T getContent() {
        return content;
    }

    public String getContentType() {
        return this.contentType;
    }

    public JavaResponse<T> withHeader(String key, String value) {
        this.headers.put(key, value);
        return this;
    }

    public JavaResponse<T> withContentType(String value) {
        this.contentType = value;
        return this;
    }

    public String[] getHeaders() {
        List<String> headersList = this.headers.entrySet()
                .stream()
                .flatMap(entry -> Stream.of(entry.getKey(), entry.getValue()))
                .collect(Collectors.toList());

        return headersList.toArray(new String[headersList.size()]);
    }
}