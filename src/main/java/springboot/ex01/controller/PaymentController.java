package springboot.ex01.controller;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import springboot.ex01.dto.PaymentRequest;
import springboot.ex01.dto.RefundRequest;
import springboot.ex01.service.PaymentService;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    @PostMapping("/domestic")
    public ResponseEntity<String> domesticPayment(@RequestBody PaymentRequest request) {
        return ResponseEntity.ok(paymentService.processDomesticPayment(request));
    }

    @PostMapping("/international")
    public ResponseEntity<String> internationalPayment(@RequestBody PaymentRequest request) {
        return ResponseEntity.ok(paymentService.processInternationalPayment(request));
    }

    @PostMapping("/refund")
    public ResponseEntity<String> refund(@Valid @RequestBody RefundRequest request) {
        return ResponseEntity.ok(paymentService.processRefund(request));
    }
}

