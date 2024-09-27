package app.english_learning_app.exception;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.http.client.ClientHttpResponse;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.web.client.HttpMessageConverterExtractor;
import org.springframework.web.client.ResponseErrorHandler;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

public class RestClientErrorHandler implements ResponseErrorHandler {

    private Consumer<List<HttpMessageConverter<?>>> messageConvertersConsumer;

    @Override
    public boolean hasError(ClientHttpResponse response) throws IOException {

        return (response.getStatusCode().is4xxClientError() || response.getStatusCode().is5xxServerError());
    }


    @Override
    public void handleError(ClientHttpResponse response) throws IOException {
        List<HttpMessageConverter<?>> messageConverters = new ArrayList<>();
        messageConvertersConsumer.accept(messageConverters);

        HttpMessageConverterExtractor<JsonNode> extractor =
                new HttpMessageConverterExtractor<>(JsonNode.class, messageConverters);

        try {
            JsonNode errorNode = extractor.extractData(response);
            ErrorObject errorObject = new ErrorObject(response.getStatusCode().value(), errorNode);
            throw new RuntimeException(errorObject.getErrorResponse().asText());
        } catch (IOException e) {
            throw new RuntimeException("Exception happened during extracting error response", e);
        }
    }


    public void setMessageConverters(Consumer<List<HttpMessageConverter<?>>> messageConvertersConsumer) {
        this.messageConvertersConsumer = messageConvertersConsumer;
    }

}
