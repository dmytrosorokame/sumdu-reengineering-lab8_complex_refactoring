public abstract class Customer {

    protected String name;
    protected String surname;
    protected String email;
    protected Account account;

    public Customer(String name, String surname, String email, Account account) {
        this.name = name;
        this.surname = surname;
        this.email = email;
        this.account = account;
    }

    public abstract void withdraw(double sum, String currency);

    protected void validateCurrency(String currency) {
        if (!account.getCurrency().equals(currency)) {
            throw new RuntimeException("Can't extract withdraw " + currency);
        }
    }

    protected boolean isOverdraft() {
        return account.getMoney() < 0;
    }

    protected void withdrawWithoutFee(double sum) {
        account.setMoney(account.getMoney() - sum);
    }

    public String getFullName() {
        return name + " " + surname;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String printCustomerDaysOverdrawn() {
        return getFullName() + " " + account.getAccountDescriptionWithDaysOverdrawn();
    }

    public String printCustomerMoney() {
        return getFullName() + " " + account.getAccountDescriptionWithMoney();
    }

    public String printCustomerAccount() {
        return account.getAccountDescriptionFull();
    }

}
