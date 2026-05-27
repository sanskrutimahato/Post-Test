package com.example.paymentservice;

@Service
public class PaymentServiceClient {

    @Autowired
    private RestTemplate restTemplate;

    @CircuitBreaker(name = "paymentService", fallbackMethod = "fallbackPayment")
    public PaymentResponse callPaymentService() {

        return restTemplate.getForObject(
                "http://payment-service/pay",
                PaymentResponse.class
        );
    }

    public PaymentResponse fallbackPayment(Exception ex) {

        PaymentResponse response = new PaymentResponse();
        response.setStatus("FAILED");
        response.setMessage("Payment service unavailable");

        return response;
    }
}