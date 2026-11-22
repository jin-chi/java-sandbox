package com.example.invoice_search.dto;

import java.time.LocalDate;
import java.util.List;

import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import com.example.invoice_search.entity.Category;
import com.example.invoice_search.entity.Grade;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InvoiceRequestDto {

    @Size(min = 1, max = 100, message = "1〜50文字で指定してください")
    private String invoiceNumber;

    @Size(min = 1, max = 4, message = "1〜4件で指定してください")
    private List<Category> categories;

    @Min(value = 0, message = "0以上の値を指定してください")
    private Long amountFrom;

    @Min(value = 0, message = "0以上の値を指定してください")
    private Long amountTo;

    @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$", message = "指定された値が不正です")
    private LocalDate periodFrom;

    @Pattern(regexp = "^\\d{4}-\\d{2}-\\d{2}$", message = "指定された値が不正です")
    private LocalDate periodTo;

    @Size(min = 1, max = 100, message = "1〜50文字で指定してください")
    private String companyName;

    private Grade grade;

    private Boolean excludeVoided;

    @Size(min = 1, max = 100, message = "1〜50文字で指定してください")
    private String keyword;

    private Boolean hasFailedPayment;

    @AssertTrue(message = "periodFrom は periodTo 以前の日付で指定してください")
    private boolean isValidPeriod() {
        if (periodFrom == null || periodTo == null) return true;
        return periodFrom.isAfter(periodTo);
    }

    @AssertTrue(message = "amountFrom は amountTo 以下で指定してください")
    private boolean isValidAmount() {
        if (amountFrom == null || amountTo == null) return true;
        return amountFrom <= amountTo;
    }

    public boolean isEmpty() {
        return !StringUtils.hasText(companyName)
                && CollectionUtils.isEmpty(categories)
                && amountFrom == null
                && amountTo == null
                && periodFrom == null
                && periodTo == null
                && !StringUtils.hasText(companyName)
                && grade == null
                && (excludeVoided == null || !excludeVoided)
                && !StringUtils.hasText(keyword)
                && (hasFailedPayment == null || !hasFailedPayment);
    }
}
