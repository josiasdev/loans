package com.github.josiasdev.loans.controller;

import com.github.josiasdev.loans.domain.LoanNotAvailableException;
import com.github.josiasdev.loans.dto.CustomerLoanRequest;
import com.github.josiasdev.loans.dto.CustomerLoanResponse;
import com.github.josiasdev.loans.service.LoanService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping(value = "/customer-loans")
    public ResponseEntity<CustomerLoanResponse> customerLoans(@RequestBody @Valid  CustomerLoanRequest loanRequest) throws LoanNotAvailableException {
        var loanResponse = loanService.checkLoanAvailability(loanRequest);

        return ResponseEntity.ok(loanResponse);
    }
}
