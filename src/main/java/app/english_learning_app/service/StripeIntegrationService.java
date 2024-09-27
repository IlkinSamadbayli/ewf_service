package app.english_learning_app.service;

import app.english_learning_app.config.AppProperties;
import app.english_learning_app.model.dto.request.StripePaymentSessionRequest;
import app.english_learning_app.model.dto.request.StripeProductRequest;
import app.english_learning_app.model.dto.request.StripePriceRequest;
import app.english_learning_app.model.dto.response.StripePaymentSessionResponse;
import app.english_learning_app.model.dto.response.StripePriceResponse;
import app.english_learning_app.model.dto.response.StripeProductResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestClient;


@Service
@Slf4j
@RequiredArgsConstructor
public class StripeIntegrationService {

//    @Value("${stripe_api_key}")
//    private String apiKey ;



    private final RestClient restClientBeanPayment;
    private final AppProperties appProperties;




    public StripeProductResponse createStripeProduct(StripeProductRequest requestBody){
        MultiValueMap<String, Object> map= new LinkedMultiValueMap<String,Object>();
        map.add("name", requestBody.getProductName());

        return  restClientBeanPayment.post().uri("v1/products")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .header(HttpHeaders.AUTHORIZATION ,"Bearer " + appProperties.getStripeApiKey())
                .body(map)
                .retrieve().body(StripeProductResponse.class);

    }

    public StripePriceResponse  createStripePriceSession(StripePriceRequest requestBody ){
        MultiValueMap<String, Object> map= new LinkedMultiValueMap<String,Object>();
        map.add("currency", requestBody.getCurrency());
        map.add("product" ,requestBody.getProduct());
        map.add("unit_amount" ,requestBody.getAmount());

        return  restClientBeanPayment.post().uri("v1/prices")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .header(HttpHeaders.AUTHORIZATION ,"Bearer " + appProperties.getStripeApiKey())
                .body(map)
                .retrieve().body(StripePriceResponse.class);


    }

    public StripePaymentSessionResponse createStripePaymentSession(StripePaymentSessionRequest requestBody){

        MultiValueMap map= new LinkedMultiValueMap<String,Object>();
        map.add("line_items[0][price]" ,requestBody.getItems().getPriceItems().getId());
        map.add("line_items[0][quantity]" ,requestBody.getItems().getQuantity());
        map.add("mode" ,requestBody.getMode());
        map.add("success_url" ,requestBody.getSuccessUrl());
        map.add("cancel_url" ,requestBody.getCancelUrl());

        return  restClientBeanPayment.post().uri("v1/checkout/sessions")
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .header(HttpHeaders.AUTHORIZATION ,"Bearer " + appProperties.getStripeApiKey())
                .body(map)
                .retrieve().body(StripePaymentSessionResponse.class);
    }

    public StripePaymentSessionResponse retrieveStripePaymentSession(String sessionId){
        return  restClientBeanPayment.post().uri("v1/checkout/sessions/"+sessionId)
                .contentType(MediaType.APPLICATION_FORM_URLENCODED)
                .header(HttpHeaders.AUTHORIZATION ,"Bearer " + appProperties.getStripeApiKey())
                .retrieve().body(StripePaymentSessionResponse.class);
    }

}
