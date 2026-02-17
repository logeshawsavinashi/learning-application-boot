package com.example.paymentservice.service;

import com.example.paymentservice.dto.PaymentRequest;
import com.example.paymentservice.dto.PaymentResponse;
import com.example.paymentservice.model.Payment;
import com.example.paymentservice.model.PaymentMethod;
import com.example.paymentservice.model.PaymentStatus;
import com.example.paymentservice.repository.PaymentRepository;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Transactional
    @CircuitBreaker(name = "paymentService", fallbackMethod = "initiatePaymentFallback")
    @Retry(name = "paymentService")
    public PaymentResponse initiatePayment(PaymentRequest request) {
        // Validate request
        if (request.getCourseId() == null && request.getPackageId() == null) {
            throw new RuntimeException("Either courseId or packageId must be provided");
        }

        // Create payment record
        Payment payment = new Payment();
        payment.setUserId(request.getUserId());
        payment.setOrderId(generateOrderId());
        payment.setCourseId(request.getCourseId());
        payment.setPackageId(request.getPackageId());
        payment.setAmount(request.getAmount());
        payment.setStatus(PaymentStatus.INITIATED);
        payment.setPaymentMethod(PaymentMethod.valueOf(request.getPaymentMethod()));

        // Apply discount if provided
        BigDecimal discountAmount = applyDiscount(request.getDiscountCode(), request.getAmount());
        payment.setDiscountAmount(discountAmount);
        payment.setFinalAmount(request.getAmount().subtract(discountAmount));

        Payment savedPayment = paymentRepository.save(payment);

        return convertToResponse(savedPayment);
    }

    public PaymentResponse initiatePaymentFallback(PaymentRequest request, Exception e) {
        // Fallback: Log error and return error response
        PaymentResponse response = new PaymentResponse();
        response.setOrderId("FALLBACK-" + UUID.randomUUID().toString());
        response.setStatus("FAILED");
        return response;
    }

    @Transactional
    @CircuitBreaker(name = "paymentService", fallbackMethod = "processPaymentFallback")
    public PaymentResponse processPayment(String orderId, String transactionId) {
        Payment payment = paymentRepository.findByOrderId(orderId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));

        if (payment.getStatus() == PaymentStatus.COMPLETED) {
            throw new RuntimeException("Payment already completed");
        }

        payment.setStatus(PaymentStatus.PROCESSING);
        paymentRepository.save(payment);

        // Simulate payment gateway processing
        boolean paymentSuccess = processWithPaymentGateway(payment);

        if (paymentSuccess) {
            payment.setStatus(PaymentStatus.COMPLETED);
            payment.setTransactionId(transactionId);
            payment.setCompletedAt(LocalDateTime.now());

            // Notify user service to promote user to learner (first purchase)
            notifyUserService(payment.getUserId());

        } else {
            payment.setStatus(PaymentStatus.FAILED);
        }

        Payment updatedPayment = paymentRepository.save(payment);
        return convertToResponse(updatedPayment);
    }

    public PaymentResponse processPaymentFallback(String orderId, String transactionId, Exception e) {
        PaymentResponse response = new PaymentResponse();
        response.setOrderId(orderId);
        response.setStatus("PROCESSING_FAILED");
        return response;
    }

    public List<PaymentResponse> getUserPayments(Long userId) {
        return paymentRepository.findByUserId(userId).stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    public PaymentResponse getPaymentByOrderId(String orderId) {
        Payment payment = paymentRepository.findByOrderId(orderId)
                .orElseThrow(() -> new RuntimeException("Payment not found"));
        return convertToResponse(payment);
    }

    private String generateOrderId() {
        return "ORD-" + System.currentTimeMillis() + "-" + UUID.randomUUID().toString().substring(0, 8);
    }

    private BigDecimal applyDiscount(String discountCode, BigDecimal amount) {
        // Simple discount logic - can be enhanced with external discount service
        if (discountCode == null || discountCode.isEmpty()) {
            return BigDecimal.ZERO;
        }

        // Example: 10% discount for code "WELCOME10"
        if ("WELCOME10".equals(discountCode)) {
            return amount.multiply(BigDecimal.valueOf(0.10));
        }

        return BigDecimal.ZERO;
    }

    private boolean processWithPaymentGateway(Payment payment) {
        // Simulate payment gateway call
        // In real scenario, integrate with Stripe, PayPal, etc.
        try {
            Thread.sleep(1000); // Simulate processing time
            return true; // Success
        } catch (InterruptedException e) {
            return false;
        }
    }

    private void notifyUserService(Long userId) {
        try {
            // Call user service to promote user to learner
            String userServiceUrl = "http://localhost:8081/api/users/" + userId + "/promote-to-learner";
            restTemplate.postForEntity(userServiceUrl, null, String.class);
        } catch (Exception e) {
            // Log error but don't fail payment
            System.err.println("Failed to notify user service: " + e.getMessage());
        }
    }

    private PaymentResponse convertToResponse(Payment payment) {
        PaymentResponse response = new PaymentResponse();
        response.setId(payment.getId());
        response.setOrderId(payment.getOrderId());
        response.setUserId(payment.getUserId());
        response.setCourseId(payment.getCourseId());
        response.setPackageId(payment.getPackageId());
        response.setAmount(payment.getAmount());
        response.setDiscountAmount(payment.getDiscountAmount());
        response.setFinalAmount(payment.getFinalAmount());
        response.setStatus(payment.getStatus().name());
        response.setPaymentMethod(payment.getPaymentMethod() != null ? payment.getPaymentMethod().name() : null);
        response.setTransactionId(payment.getTransactionId());
        response.setCreatedAt(payment.getCreatedAt());
        response.setCompletedAt(payment.getCompletedAt());
        return response;
    }
}
