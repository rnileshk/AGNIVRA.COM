package com.agnivra.backend.payment.dto;

import java.math.BigDecimal;

public class CreatePaymentRequest {

    private String invoiceId;
    private String clientEmail;
    private String clientName;
    private BigDecimal amount;
    private String method;
    private String transactionId;

    public CreatePaymentRequest() {
    }

    public String getInvoiceId() {
        return invoiceId;
    }

    public String getClientEmail() {
        return clientEmail;
    }

    public String getClientName() {
        return clientName;
    }

    public BigDecimal getAmount() {
        return amount;
    }

    public String getMethod() {
        return method;
    }

    public String getTransactionId() {
        return transactionId;
    }

    public void setInvoiceId(String invoiceId) {
        this.invoiceId = invoiceId;
    }

    public void setClientEmail(String clientEmail) {
        this.clientEmail = clientEmail;
    }

    public void setClientName(String clientName) {
        this.clientName = clientName;
    }

    public void setAmount(BigDecimal amount) {
        this.amount = amount;
    }

    public void setMethod(String method) {
        this.method = method;
    }

    public void setTransactionId(String transactionId) {
        this.transactionId = transactionId;
    }
}