package app.english_learning_app.config;
import app.english_learning_app.exception.RestClientErrorHandler;
import app.english_learning_app.interceptors.LoggingInterceptor;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import org.apache.hc.client5.http.impl.classic.HttpClients;
import org.apache.hc.client5.http.impl.io.PoolingHttpClientConnectionManagerBuilder;
import org.apache.hc.client5.http.io.HttpClientConnectionManager;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.client.ClientHttpRequestInterceptor;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.function.Consumer;

@Configuration
@Slf4j
@RequiredArgsConstructor
public class RestConfig {

    private final AppProperties appProperties;
//    @Value("${baseUrl}")
//    private String baseUrl;
//
//    @Value("${paymentUrl}")
//    private String paymentUrl;

    @Bean(name = "restClientBean")
    public RestClient restClientBean() {
        try {

            final HttpClientConnectionManager cm = PoolingHttpClientConnectionManagerBuilder.create()
                    .build();

            CloseableHttpClient httpClient = HttpClients.custom()
                    .setConnectionManager(cm)
                    .evictExpiredConnections()
                    .build();

            Consumer<List<ClientHttpRequestInterceptor>> interceptors = interceptorsList -> {
                interceptorsList.add(new LoggingInterceptor());
            };

            Consumer<List<HttpMessageConverter<?>>> converters = convertersList -> {
                convertersList.add(new MappingJackson2HttpMessageConverter());
            };

            RestClientErrorHandler restClientErrorHandler = new RestClientErrorHandler();
            restClientErrorHandler.setMessageConverters(converters);

            return RestClient.builder()
                    .requestFactory(new HttpComponentsClientHttpRequestFactory(httpClient))
                    .baseUrl(appProperties.getVerifyMailBaseUrl())
                    .messageConverters(converters)
                    .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)
                    .defaultStatusHandler(restClientErrorHandler)
                    .requestInterceptors(interceptors)
                    .build();

        } catch (Exception ex) {
            throw new IllegalStateException("Error creating RestClient for verifelia", ex);
        }
    }

    @Bean("restClientBeanPayment")
    public RestClient restClientBeanPayment() {
        try {

            final HttpClientConnectionManager cm = PoolingHttpClientConnectionManagerBuilder.create()
                    .build();

            CloseableHttpClient httpClient = HttpClients.custom()
                    .setConnectionManager(cm)
                    .evictExpiredConnections()
                    .build();

            Consumer<List<ClientHttpRequestInterceptor>> interceptors = interceptorsList -> {
                interceptorsList.add(new LoggingInterceptor());
            };

            Consumer<List<HttpMessageConverter<?>>> converters = convertersList -> {
                convertersList.add(new MappingJackson2HttpMessageConverter());
            };

            RestClientErrorHandler restClientErrorHandler = new RestClientErrorHandler();
            restClientErrorHandler.setMessageConverters(converters);

            return RestClient.builder()
                    .requestFactory(new HttpComponentsClientHttpRequestFactory(httpClient))
                    .baseUrl(appProperties.getPaymentUrl())
                    .messageConverters(converters)
                    .defaultHeader(HttpHeaders.CONTENT_TYPE, MediaType.APPLICATION_JSON_VALUE)

                    .defaultStatusHandler(restClientErrorHandler)
                    .requestInterceptors(interceptors)
                    .build();

        } catch (Exception ex) {
            throw new IllegalStateException("Error creating RestClient for stripe", ex);
        }
    }

}
