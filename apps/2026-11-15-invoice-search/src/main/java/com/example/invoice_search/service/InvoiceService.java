package com.example.invoice_search.service;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.invoice_search.dto.InvoiceRequestDto;
import com.example.invoice_search.dto.InvoiceResponseDto;
import com.example.invoice_search.dto.PageResponse;
import com.example.invoice_search.entity.Invoice;
import com.example.invoice_search.exception.InvoiceNotFoundException;
import com.example.invoice_search.repository.InvoiceRepository;
import com.example.invoice_search.repository.InvoiceSpecifications;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InvoiceService {

    private final InvoiceRepository invoiceRepo;

    public PageResponse<InvoiceResponseDto> searchInvoices(InvoiceRequestDto req, Pageable pageable) {

        Specification<Invoice> spec = InvoiceSpecifications.containsInvoiceNumber(req.getInvoiceNumber())
                .and(InvoiceSpecifications.inCategory(req.getCategories()))
                .and(InvoiceSpecifications.greaterThanOrEqualAmount(req.getAmountFrom()))
                .and(InvoiceSpecifications.lessThanOrEqualAmount(req.getAmountTo()))
                .and(InvoiceSpecifications.greaterThanOrEqualDueOn(req.getPeriodFrom()))
                .and(InvoiceSpecifications.lessThanOrEqualIssuedOn(req.getPeriodTo()))
                .and(InvoiceSpecifications.containsCompanyName(req.getCompanyName()))
                .and(InvoiceSpecifications.hasGrade(req.getGrade()))
                .and(InvoiceSpecifications.isExcludeVoided(req.getExcludeVoided()))
                .and(InvoiceSpecifications.containsKeyword(req.getKeyword()))
                .and(InvoiceSpecifications.hasFailedPayment(req.getHasFailedPayment()));

        Page<Invoice> page = invoiceRepo.findAll(spec, pageable);

        return PageResponse.from(page.map(InvoiceResponseDto::from));
    }

    @Transactional(readOnly = true)
    public InvoiceResponseDto getInvoice(Long id) {
        Invoice invoice = invoiceRepo.findById(id)
                .orElseThrow(() -> new InvoiceNotFoundException("指定された請求書が見つかりませんでした"));
        return InvoiceResponseDto.from(invoice);
    }
}
