package com.example.invoice_search.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;

import com.example.invoice_search.entity.Category;
import com.example.invoice_search.entity.Grade;
import com.example.invoice_search.entity.Invoice;
import com.example.invoice_search.entity.InvoiceStatus;

public record InvoiceResponseDto(
        Long id,
        String invoiceNumber,
        Category category,
        InvoiceStatus status,
        Long amount,
        LocalDate issuedOn,
        LocalDate dueOn,
        LocalDateTime voidedAt,
        Long customerId,
        String customerCode,
        String companyName,
        Grade grade) {
    public static InvoiceResponseDto from(Invoice invoice) {
        return new InvoiceResponseDto(
                invoice.getId(),
                invoice.getInvoiceNumber(),
                invoice.getCategory(),
                invoice.getStatus(),
                invoice.getAmount(),
                invoice.getIssuedOn(),
                invoice.getDueOn(),
                invoice.getVoidedAt(),
                invoice.getCustomer().getId(),
                invoice.getCustomer().getCustomerCode(),
                invoice.getCustomer().getCompanyName(),
                invoice.getCustomer().getGrade());
    }
}
