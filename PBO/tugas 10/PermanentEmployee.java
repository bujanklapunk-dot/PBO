class PermanentEmployee extends Employee implements Taxable {
    private double allowance; // tunjangan

    public PermanentEmployee(String name, String id,
                             double baseSalary, double allowance) {
        super(name, id, baseSalary);
        this.allowance = allowance;
    }

    public double getAllowance() {
        return allowance;
    }

    @Override // kewajiban dari Payable (lewat Employee)
    public double calculatePay() {
        return getBaseSalary() + allowance;
    }

    @Override // kewajiban dari Taxable
    public double calculateTax() {
        return calculatePay() * TAX_RATE;
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.printf("Allowance : %.2f%n", allowance);
        System.out.printf("Total Pay : %.2f%n", calculatePay());
        System.out.printf("Tax (5%%)  : %.2f%n", calculateTax());
    }
}
