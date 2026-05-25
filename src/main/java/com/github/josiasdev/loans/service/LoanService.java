package com.github.josiasdev.loans.service;

import com.github.josiasdev.loans.domain.Loan;
import com.github.josiasdev.loans.domain.LoanNotAvailableException;
import com.github.josiasdev.loans.domain.LoanType;
import com.github.josiasdev.loans.dto.CustomerLoanRequest;
import com.github.josiasdev.loans.dto.CustomerLoanResponse;
import com.github.josiasdev.loans.dto.LoanResponse;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class LoanService {
    public CustomerLoanResponse checkLoanAvailability(CustomerLoanRequest loanRequest) throws LoanNotAvailableException {
        var customer = loanRequest.toCustomer();
        var loan = new Loan(customer);

        List<LoanResponse> loans = new ArrayList<>();

        if (loan.isPersonalLoanAvailable()){
            loans.add(new LoanResponse(LoanType.PERSONAL, loan.getPersonalLoanInterestRate()));
        }

        if (loan.isConsigmentLoanAvailable()){
            loans.add(new LoanResponse(LoanType.CONSIGNMENT, loan.getConsigmentLoanInterestRate()));
        }

        if (loan.isGuaranteedLoanAvailable()){
            loans.add(new LoanResponse(LoanType.GUARANTEED, loan.getGuaranteedLoanInterestRate()));
        }

        return new CustomerLoanResponse(loanRequest.name(), loans);
    }
}
