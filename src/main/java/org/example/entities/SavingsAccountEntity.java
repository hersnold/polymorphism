package org.example.entities;

public class SavingsAccountEntity extends AccountEntity {
    private Double interestRate;

    public SavingsAccountEntity(){
    }

    public SavingsAccountEntity(Integer numberAccount, String holderAccount, Double balanceAccount, Double interestRate) {
        super(numberAccount, holderAccount, balanceAccount);
        this.interestRate = interestRate;
    }

    public Double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(Double interestRate) {
        this.interestRate = interestRate;
    }

    public void updateBalance(){
        balanceAccount += balanceAccount * interestRate;
    }

    @Override
    public void withDraw(double amount){
        balanceAccount -= amount;
    }

}
