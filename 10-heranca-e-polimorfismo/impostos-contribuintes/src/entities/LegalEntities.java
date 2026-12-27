package entities;

public class LegalEntities extends TaxPayers{
    private Integer numberOfEmployees;

    public LegalEntities() {
    }

    public LegalEntities(String name, Double annualIncome, Integer numberOfEmployees) {
        super(name, annualIncome);
        this.numberOfEmployees = numberOfEmployees;
    }

    public Integer getNumberOfEmployees() {
        return numberOfEmployees;
    }

    public void setNumberOfEmployees(Integer numberOfEmployees) {
        this.numberOfEmployees = numberOfEmployees;
    }

    @Override
    public double tax() {
        double taxPaid = 0.0;
        if (getNumberOfEmployees() > 10) {
            taxPaid = getAnnualIncome() * 0.14;

        } else{
            taxPaid = getAnnualIncome() * 0.16;
        }
        return taxPaid;
    }
}
