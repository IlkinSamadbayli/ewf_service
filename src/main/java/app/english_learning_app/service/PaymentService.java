package app.english_learning_app.service;

import app.english_learning_app.dao.entity.StripePaymentOrderEntity;
import app.english_learning_app.dao.entity.StripePaymentSessionEntity;
import app.english_learning_app.dao.entity.StripeProductEntity;
import app.english_learning_app.model.LineItems;
import app.english_learning_app.model.base.GenericResponse;
import app.english_learning_app.model.dto.request.StripePaymentSessionRequest;
import app.english_learning_app.model.dto.request.StripePriceRequest;
import app.english_learning_app.model.dto.request.StripeProductRequest;
import app.english_learning_app.model.dto.response.StripePaymentSessionResponse;
import app.english_learning_app.model.dto.response.StripePriceResponse;
import app.english_learning_app.model.dto.response.StripeProductResponse;
import app.english_learning_app.model.enumclasses.PaymentModeType;
import app.english_learning_app.repository.StripePaymentOrderRepo;
import app.english_learning_app.repository.StripePaymentSessionRepo;
import app.english_learning_app.repository.StripeProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {
    private final StripeIntegrationService integrationService;
    private StripeProductRepository productRepository;
    private StripePaymentOrderRepo paymentOrderRepository;
    private StripePaymentSessionRepo paymentSessionRepository;

    @Autowired
    public void setProductRepository(StripeProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Autowired
    public void setPaymentOrderRepository(StripePaymentOrderRepo paymentOrderRepository) {
        this.paymentOrderRepository = paymentOrderRepository;
    }

    @Autowired
    public void setPaymentSessionRepository(StripePaymentSessionRepo paymentSessionRepository) {
        this.paymentSessionRepository = paymentSessionRepository;
    }

    public ResponseEntity<String> createProduct(StripeProductRequest requestBody) {
        try {
            if (productRepository.findByProductName(requestBody.getProductName()).isEmpty()) {
                StripeProductResponse response = integrationService.createStripeProduct(requestBody);
                StripeProductEntity entity = StripeProductEntity.builder().productName(response.getName()).stripeProductId(response.getId()).build();
                productRepository.save(entity);
            } else throw new RuntimeException("Qeyd edilen product adi artiq bazada movcuddur");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(e.getMessage());
        }
        return ResponseEntity.status(HttpStatus.OK).body("Created");
    }


    public ResponseEntity<GenericResponse> createPriceSession(StripePriceRequest requestBody) {
        try {
            StripeProductEntity productEntity = productRepository.findByProductName("LearnengwithFarid").get();
            requestBody.setProduct(productEntity.getStripeProductId());
            requestBody.setCurrency("AZN");

            StripePriceResponse priceResponse;
            try {
                priceResponse = integrationService.createStripePriceSession(requestBody);
            } catch (Exception exception) {
                log.error("Stripe Integration Error {}", exception);
                throw new RuntimeException("Stripe Price Session Integration Error");
            }
            if (priceResponse == null) {
                throw new RuntimeException("Stripe Price Response is null");
            }

            StripePaymentOrderEntity paymentOrderEntity = StripePaymentOrderEntity.builder().currency(requestBody.getCurrency())
                    .amount(requestBody.getAmount()).productEntity(productEntity).priceId(priceResponse.getPriceId())
                    .build();


            paymentOrderRepository.save(paymentOrderEntity);

            ResponseEntity<GenericResponse> genericResponse = createPaymentSession(paymentOrderEntity);
            if (genericResponse.getStatusCode().is2xxSuccessful()) {
                return genericResponse;
            } else {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body(new GenericResponse(false, genericResponse.getBody().getMessage()));
            }


        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GenericResponse(false,
                    e.getMessage()));
        }

    }

    public ResponseEntity<GenericResponse> createPaymentSession(StripePaymentOrderEntity priceSessionEntity) {
        try {
            LineItems lineItems = LineItems.builder().
                    priceItems(LineItems.Price.builder().id(priceSessionEntity.getPriceId()).build())
                    .quantity(1)
                    .build();

            StripePaymentSessionRequest paymentSessionRequest = StripePaymentSessionRequest.builder()
                    .items(lineItems)
                    .mode(PaymentModeType.payment)
                    .successUrl("http://localhost:9999/english-learning-app/api/v1/payment/success")
                    .cancelUrl("http://localhost:9999/english-learning-app/api/v1/payment/cancel").build();


            StripePaymentSessionResponse paymentSessionResponse;
            try {
                paymentSessionResponse =
                        integrationService.createStripePaymentSession(paymentSessionRequest);
            } catch (Exception exception) {
                log.error("Stripe Integration Error {}", exception);
                throw new RuntimeException("Stripe Payment Session Integration Error");
            }

            if (paymentSessionResponse == null) {
                return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(
                        new GenericResponse(false, "Stripe Payment Session is null")
                );
            }

            StripePaymentSessionEntity entity = StripePaymentSessionEntity.builder()
                    .creationDate(LocalDateTime.now())
                    .sessionId(paymentSessionResponse.getSessionId())
                    .paymentOrderEntity(priceSessionEntity)
                    .paymentStatus(paymentSessionResponse.getPaymentStatus())
                    .url(paymentSessionResponse.getUrl()).build();

//            try {
//                Thread.sleep(2000);
//                StripePaymentSessionResponse retrievePaymentSessionResponse = integrationService.retrieveStripePaymentSession(paymentSessionResponse.getSessionId());
//
//                entity.setPaymentStatus(retrievePaymentSessionResponse.getPaymentStatus());
//
//
//            } catch (Exception exception) {
//                log.error("Stripe Integration Error {}", exception);
//
//            }
            paymentSessionRepository.save(entity);

            Map<String, String> returnUrl = new HashMap<>();
            returnUrl.put("url", paymentSessionResponse.getUrl());


            return ResponseEntity.status(HttpStatus.OK).body(new GenericResponse(true, "ok", returnUrl));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(new GenericResponse(false,
                    e.getMessage()));
        }

    }
}
