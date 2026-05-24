package springboot.ex01.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import springboot.ex01.annotation.RequireManagerApproval;
import springboot.ex01.annotation.RequireOtp;
import springboot.ex01.dto.PaymentRequest;
import springboot.ex01.dto.RefundRequest;
import springboot.ex01.entity.Transaction;
import springboot.ex01.repository.TransactionRepository;

import java.util.UUID;

@Service
public class PaymentService {

    @Autowired
    private TransactionRepository transactionRepository;

    public String processDomesticPayment(PaymentRequest request) {
        Transaction tx = new Transaction(null, UUID.randomUUID().toString(), request.getAmount(), request.getCurrency(), "DOMESTIC");
        transactionRepository.save(tx);
        return "Domestic payment processed: " + request.getAmount() + " " + request.getCurrency();
    }

    @RequireOtp
    public String processInternationalPayment(PaymentRequest request) {
        Transaction tx = new Transaction(null, UUID.randomUUID().toString(), request.getAmount(), request.getCurrency(), "INTERNATIONAL");
        transactionRepository.save(tx);
        return "International payment processed: " + request.getAmount() + " " + request.getCurrency();
    }

    @RequireManagerApproval
    public String processRefund(RefundRequest request) {
        Transaction tx = new Transaction(null, request.getTransactionCode(), request.getAmount(), "UNKNOWN", "REFUND");
        transactionRepository.save(tx);
        return "Refund processed for transaction: " + request.getTransactionCode() + " with amount: " + request.getAmount();
    }
}
