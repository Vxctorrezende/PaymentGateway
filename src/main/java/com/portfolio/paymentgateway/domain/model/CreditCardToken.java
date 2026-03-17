package main.java.com.portfolio.paymentgateway.domain.model;

public record CreditCardToken(String token) {
    public CreditCardToken {
        if (token == null || token.isBlank()){
            throw new IllegalArgumentException("Token cannot be blank");
        }
    }
}
