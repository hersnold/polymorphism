package org.example.entities;

public class AccountEntity {

    private Integer numberAccount;
    private String holderAccount;
    protected Double balanceAccount;

    public AccountEntity(){
    }

    public AccountEntity(Integer numberAccount, String holderAccount, Double balanceAccount) {
        this.numberAccount = numberAccount;
        this.holderAccount = holderAccount;
        this.balanceAccount = balanceAccount;
    }

    public Double getBalanceAccount() {
        return balanceAccount;
    }

    public void setBalanceAccount(Double balanceAccount) {
        this.balanceAccount = balanceAccount;
    }

    public String getHolderAccount() {
        return holderAccount;
    }

    public void setHolderAccount(String holderAccount) {
        this.holderAccount = holderAccount;
    }

    public Integer getNumberAccount() {
        return numberAccount;
    }

//    @Override
//    public String toString() {
//        StringBuilder sb = new StringBuilder();
//
//        sb.append("Account number: " + numberAccount + "\n");
//        sb.append(" Account holder: " + holderAccount + "\n");
//        sb.append(" Account balance: $" + balanceAccount);
//        return sb.toString();
//    }

    public void withDraw(double amount){
        balanceAccount -= amount + 5;
    }

    public void deposit(double amount){
        balanceAccount += amount;
        System.out.println("valor atual: $" + this);
    }
}
