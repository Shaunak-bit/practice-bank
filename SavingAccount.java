package Practice;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class SavingAccount extends BankAccount {
    private static final BigDecimal MONTHS_IN_YEAR = BigDecimal.valueOf(12);
    private final BigDecimal interestRate;

    public SavingAccount(String account, String owner, BigDecimal balance, BigDecimal interestRate) {
        super(account, owner, balance);
        if(interestRate.compareTo(BigDecimal.ZERO) < 0){
            throw new IllegalArgumentException("Interest must be >0");
        }
        this.interestRate = interestRate;
    }

    @Override
    public String getType(){
        return  "SAVINGS";
    }
    public BigDecimal getInterestRate() {
        return interestRate;
    }
    public BigDecimal monthlyInterest() {
        return getBalance()
                .multiply(interestRate)
                .divide(MONTHS_IN_YEAR, 2, RoundingMode.HALF_UP);
    }
}
