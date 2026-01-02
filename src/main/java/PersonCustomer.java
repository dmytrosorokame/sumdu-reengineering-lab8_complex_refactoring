public class PersonCustomer extends Customer {

    public PersonCustomer(String name, String surname, String email, Account account) {
        super(name, surname, email, account);
    }

    @Override
    public void withdraw(double sum, String currency) {
        validateCurrency(currency);
        
        if (isOverdraft()) {
            double newMoney = (account.getMoney() - sum) - sum * account.overdraftFee();
            account.setMoney(newMoney);
        } else {
            withdrawWithoutFee(sum);
        }
    }

}

