package entities;

public class Individuals extends TaxPayers {
    private Double healthCareSpending;

    public Individuals() {
    }

    public Individuals(String name, Double annualIncome, Double healthCareSpending) {
        super(name, annualIncome);
        this.healthCareSpending = healthCareSpending;
    }

    public Double getHealthCareSpending() {
        return healthCareSpending;
    }

    public void setHealthCareSpending(Double healthCareSpending) {
        this.healthCareSpending = healthCareSpending;
    }

    @Override
    public double tax() {
        double taxPaid = 0.0;
        if (getAnnualIncome() < 20000.00) {
            taxPaid = getAnnualIncome() * 0.15;

        } else {
            taxPaid = getAnnualIncome() * 0.25;
        }
        if (getHealthCareSpending() != 0) {
            taxPaid += -getHealthCareSpending() / 2;
        }
        return taxPaid;
    }
}
