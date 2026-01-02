public class Account {

    private String iban;
    private boolean premium;
    private int daysOverdrawn;
    private Money money;
    private Customer customer;

    public Account(boolean premium, int daysOverdrawn) {
        super();
        this.premium = premium;
        this.daysOverdrawn = daysOverdrawn;
    }


    public double bankcharge() {
        double result = 4.5;
        result += overdraftCharge();
        return result;
    }

    private double overdraftCharge() {
        if (isPremium()) {
            double result = 10;
            if (getDaysOverdrawn() > 7)
                result += (getDaysOverdrawn() - 7) * 1.0;
            return result;
        } else
            return getDaysOverdrawn() * 1.75;
    }

    public double overdraftFee() {
        if (isPremium()) {
            return 0.10;
        } else {
            return 0.20;
        }
    }

    public int getDaysOverdrawn() {
        return daysOverdrawn;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public void setMoney(double amount) {
        if (money == null) {
            money = new Money(amount, "EUR");
        } else {
            money.setAmount(amount);
        }
    }

    public double getMoney() {
        return money.getAmount();
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }


    public boolean isPremium() {
        return premium;
    }

    public String getTypeLabel() {
        return premium ? "premium" : "normal";
    }


    public String printCustomer() {
        return customer.getName() + " " + customer.getEmail();
    }


    public String getCurrency() {
        return money.getCurrency();
    }

    public void setCurrency(String currency) {
        if (money == null) {
            money = new Money(0, currency);
        } else {
            money.setCurrency(currency);
        }
    }

    public String getAccountDescriptionWithDaysOverdrawn() {
        return "Account: IBAN: " + iban + ", Days Overdrawn: " + daysOverdrawn;
    }

    public String getAccountDescriptionWithMoney() {
        return "Account: IBAN: " + iban + ", Money: " + money.getAmount();
    }

    public String getAccountDescriptionFull() {
        return "Account: IBAN: " + iban + ", Money: " + money.getAmount() + ", Account type: " + getTypeLabel();
    }

}
