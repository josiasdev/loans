package com.github.josiasdev.loans.domain;

public class Loan {
    private Customer customer;

    public Loan(Customer customer){
        this.customer = customer;
    }

    public boolean isPersonalLoanAvailable() {
        return basicLoanAvailable();
    }
    public boolean isConsigmentLoanAvailable(){
        return customer.isIcomeEqualOrGreaterThan(5000.00);
    }

    public boolean isGuaranteedLoanAvailable(){
        return basicLoanAvailable();
    }


    public double getPersonalLoanInterestRate() throws LoanNotAvailableException {
        if (isPersonalLoanAvailable()){
            return 4.0;
        }
        throw new LoanNotAvailableException();
    }

    public double getConsigmentLoanInterestRate() throws LoanNotAvailableException {
        if (isConsigmentLoanAvailable()){
            return 2.0;
        }
        throw new LoanNotAvailableException();
    }

    public double getGuaranteedLoanInterestRate() throws LoanNotAvailableException {
        if (isGuaranteedLoanAvailable()){
            return 3.0;
        }
        throw new LoanNotAvailableException();
    }

    private boolean basicLoanAvailable() {
        if (customer.isIcomeEqualOrLowerThan(3000.00)){
            return true;
        }
        return customer.isIncomeBetween(3000.00, 5000.00)
                && customer.isAgeLowerThan(30)
                && customer.isFromLocation("SP");
    }
}
