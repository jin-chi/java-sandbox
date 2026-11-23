package com.example.invoice_search.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.domain.Specification;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import com.example.invoice_search.entity.Category;
import com.example.invoice_search.entity.Grade;
import com.example.invoice_search.entity.Invoice;
import com.example.invoice_search.entity.Payment;
import com.example.invoice_search.entity.PaymentStatus;

import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.Subquery;

public class InvoiceSpecifications {

    static public Specification<Invoice> containsInvoiceNumber(String invoiceNumber) {
        return (root, query, cb) -> {
            if (!StringUtils.hasText(invoiceNumber))
                return null;
            String key = "%" + invoiceNumber + "%";
            return cb.like(root.get("invoiceNumber"), key);
        };
    }

    static public Specification<Invoice> inCategory(List<Category> categories) {
        return (root, query, cb) -> CollectionUtils.isEmpty(categories) ? null
                : root.get("category").in(categories);
    }

    static public Specification<Invoice> greaterThanOrEqualAmount(Long amountFrom) {
        return (root, query, cb) -> amountFrom == null ? null
                : cb.greaterThanOrEqualTo(root.get("amount"), amountFrom);
    }

    static public Specification<Invoice> lessThanOrEqualAmount(Long amountTo) {
        return (root, query, cb) -> amountTo == null ? null
                : cb.lessThanOrEqualTo(root.get("amount"), amountTo);
    }

    static public Specification<Invoice> greaterThanOrEqualDueOn(LocalDate periodFrom) {
        return (root, query, cb) -> periodFrom == null ? null
                : cb.greaterThanOrEqualTo(root.get("dueOn"), periodFrom);
    }

    static public Specification<Invoice> lessThanOrEqualIssuedOn(LocalDate periodTo) {
        return (root, query, cb) -> periodTo == null ? null
                : cb.lessThanOrEqualTo(root.get("issuedOn"), periodTo);
    }

    static public Specification<Invoice> containsCompanyName(String companyName) {
        return (root, query, cb) -> {
            if (!StringUtils.hasText(companyName))
                return null;
            String key = "%" + companyName + "%";
            return cb.like(root.get("customer").get("companyName"), key);
        };
    }

    static public Specification<Invoice> hasGrade(Grade grade) {
        return (root, query, cb) -> grade == null ? null
                : cb.equal(root.get("customer").get("grade"), grade);
    }

    static public Specification<Invoice> isExcludeVoided(Boolean excludeVoided) {
        return (root, query, cb) -> (excludeVoided == null || !excludeVoided) ? null
                : cb.isNull(root.get("voidedAt"));
    }

    static public Specification<Invoice> containsKeyword(String keyword) {
        return (root, query, cb) -> {
            if (!StringUtils.hasText(keyword))
                return null;
            String key = "%" + keyword + "%";
            return cb.or(
                    cb.like(root.get("invoiceNumber"), key),
                    cb.like(root.get("customer").get("companyName"), key));
        };
    }

    static public Specification<Invoice> hasFailedPayment(Boolean hasFailedPayment) {
        return (root, query, cb) -> {
            if (hasFailedPayment == null || !hasFailedPayment)
                return null;
            Subquery<Integer> subQuery = query.subquery(Integer.class);
            Root<Payment> subRoot = subQuery.from(Payment.class);
            subQuery.select(cb.literal(1));
            subQuery.where(
                    cb.equal(subRoot.get("status"), PaymentStatus.FAILED),
                    cb.equal(subRoot.get("invoice"), root));
            return cb.exists(subQuery);
        };
    }
}
