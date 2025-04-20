package app.english_learning_app.controller;

import app.english_learning_app.model.base.GenericResponse;
import app.english_learning_app.model.dto.request.StripePriceRequest;
import app.english_learning_app.model.dto.request.StripeProductRequest;
import app.english_learning_app.service.PaymentService;
import app.english_learning_app.service.StripeIntegrationService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/payment/")
public class PaymentController {


    private final PaymentService service;

    @Operation(hidden = true)
    @PostMapping("create_product")
    public ResponseEntity<String> createProduct(@RequestBody StripeProductRequest request) {
        return service.createProduct(request);
    }

    @PostMapping("create_payment")
    public ResponseEntity<GenericResponse> createPaymentSession(@RequestBody StripePriceRequest request){
        return service.createPriceSession(request);
    }

}
