package main.java.com.portfolio.paymentgateway.domain.model;

import java.time.Instant;
import java.util.UUID;

public class Payment {
    private final UUID id;
    private final String idempotencyKey;
    private final Money amount;
    private final CreditCardToken cardToken;
    private final UUID customerId;
    private PaymentStatus status;
    private final Instant createdAt;
    private Instant updatedAt;

    //Constructor para novos pagamentos
    public Payment (String idempotencyKey, Money amount, CreditCardToken cardToken, UUID customerId){
        this.id = UUID.randomUUID();
        this.idempotencyKey =  idempotencyKey;
        this.amount = amount;
        this.cardToken = cardToken;
        this.customerId = customerId;
        this.status = PaymentStatus.PENDING;
        this.createdAt = Instant.now();
        this.updatedAt = this.createdAt;


    }

    //Comportamentos do dominio (Regras de transição de estado
    public void approved(){
        validateTransition();
        this.status = PaymentStatus.APPROVED;
        this.updatedAt = Instant.now();
    }
    public void reject() {
        validateTransition();
        this.status = PaymentStatus.REJECTED;
        this.updatedAt = Instant.now();
    }
    public void fail() {
        validateTransition();
        this.status = PaymentStatus.FAILED;
        this.updatedAt = Instant.now();
    }
    private void validateTransition() {
        if (this.status != PaymentStatus.PENDING) {
            throw new IllegalStateException("Payment is already processed. Current status: " + this.status);
        }
    }

    public UUID getId() {
        return id;
    }

    public String getIdempotencyKey() {
        return idempotencyKey;
    }

    public Money getAmount() {
        return amount;
    }

    public CreditCardToken getCardToken() {
        return cardToken;
    }

    public UUID getCustomerId() {
        return customerId;
    }

    public PaymentStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
