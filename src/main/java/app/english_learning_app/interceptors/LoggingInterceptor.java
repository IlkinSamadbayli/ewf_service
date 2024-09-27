package app.english_learning_app.interceptors;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpRequest;
import org.springframework.http.client.ClientHttpRequestExecution;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.ClientHttpResponse;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

@Slf4j
public class LoggingInterceptor implements ClientHttpRequestInterceptor {

    @Override
    public ClientHttpResponse intercept(HttpRequest request, byte[] body,
                                        ClientHttpRequestExecution execution) throws IOException {
        logRequest(request, body);

        ClientHttpResponse response = execution.execute(request, body);
        return logResponse(response);
    }

    private void logRequest(HttpRequest request, byte[] body) throws IOException {

        log.info("==========================request begin==============================================");
        log.info("URI                 : {}", request.getURI());
        log.info("Method            : {}", request.getMethod());
        log.info("Headers         : {}", request.getHeaders());
        log.info("Request body: {}", new String(body, "UTF-8"));
        log.info("==========================request end================================================");
    }

    private ClientHttpResponse logResponse(ClientHttpResponse response) throws IOException {

        final ClientHttpResponse responseWrapper = new BufferingClientHttpResponseWrapper(response);
        StringBuilder inputStringBuilder = new StringBuilder();
        BufferedReader bufferedReader = new BufferedReader(
                new InputStreamReader(responseWrapper.getBody(), "UTF-8"));
        String line = bufferedReader.readLine();
        while (line != null) {
            inputStringBuilder.append(line);
            inputStringBuilder.append('\n');
            line = bufferedReader.readLine();
        }
        log.info("==========================response begin=============================================");
        log.info("Status code    : {}", responseWrapper.getStatusCode());
        log.info("Status text    : {}", responseWrapper.getStatusText());
        log.info("Headers            : {}", responseWrapper.getHeaders());
        log.info("Response body: {}", inputStringBuilder.toString());
        log.info("==========================response end===============================================");
        return responseWrapper;
    }
}
