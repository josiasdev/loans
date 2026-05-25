package com.github.josiasdev.loans.dto;

import com.github.josiasdev.loans.domain.LoanType;

public record LoanResponse(LoanType type, Double interestRate) {
}
