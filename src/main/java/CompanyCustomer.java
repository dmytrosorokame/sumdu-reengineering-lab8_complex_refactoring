public class CompanyCustomer extends Customer {

    private double overdraftDiscount = 1;

    public CompanyCustomer(String name, String email, Account account, double overdraftDiscount) {
        super(name, null, email, account);
        this.overdraftDiscount = overdraftDiscount;
    }

    @Override
    public void withdraw(double sum, String currency) {
        validateCurrency(currency);
        
        if (isOverdraft()) {
            double discountMultiplier = account.isPremium() ? overdraftDiscount / 2 : overdraftDiscount;
            double newMoney = (account.getMoney() - sum) - sum * account.overdraftFee() * discountMultiplier;
            account.setMoney(newMoney);
        } else {
            withdrawWithoutFee(sum);
        }
    }

    @Override
    public String getFullName() {
        return name;
    }

}

