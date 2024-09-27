package app.english_learning_app.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class StripeCallbacksController {

    public static final String PAYMENT_SUCCESS = "/api/v1/payment/success";
    public static final String PAYMENT_CANCEL = "/api/v1/payment/cancel";


    @GetMapping(PAYMENT_SUCCESS)
    public String paymentSuccess(Model model) {
        return "payment-success";
    }

    @GetMapping(PAYMENT_CANCEL)
    public String paymentError(Model model) {
        return "cancel";
    }

}
