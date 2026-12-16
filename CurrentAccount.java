package Practice;

import java.math.BigDecimal;

public  class CurrentAccount extends BankAccount {
    private BigDecimal overdraftLimit;
    public CurrentAccount(String account, String owner, BigDecimal balance,BigDecimal overdraftLimit){
        super(account,owner,balance);
        if(overdraftLimit.compareTo(BigDecimal.ZERO)<0){
            throw new IllegalArgumentException("Must be >0");
        }
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public String getType(){
        return "CURRENT";
    }

    public BigDecimal getOverdraftLimit() {
        return overdraftLimit;
    }
    public BigDecimal monthlyInterest() {
        return BigDecimal.ZERO;
    }
}
