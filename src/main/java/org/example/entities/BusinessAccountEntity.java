package org.example.entities;

public class BusinessAccountEntity extends AccountEntity {

    private Double loanLimitBusinessAccount;

    public BusinessAccountEntity(){
    }

    public BusinessAccountEntity(Integer numberAccount, String holderAccount, Double balanceAccount, Double loanLimitBusinessAccount) {
        super(numberAccount, holderAccount, balanceAccount);
        this.loanLimitBusinessAccount = loanLimitBusinessAccount;
    }

    public Double getLoanLimitBusinessAccount() {
        return loanLimitBusinessAccount;
    }

    public void setLoanLimitBusinessAccount(Double loanLimitBusinessAccount) {
        this.loanLimitBusinessAccount = loanLimitBusinessAccount;
    }

    public void loan(Double amount){
        if(amount <= loanLimitBusinessAccount) {
            balanceAccount += amount - 10.0;
        }
        else {
            System.out.println("without limit!!");
        }
    }

    @Override
    public void withDraw(double amount){
        super.withDraw(amount);
        balanceAccount -= 2.0;

    }
}
