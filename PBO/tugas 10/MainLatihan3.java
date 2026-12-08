public class MainLatihan3 {
    public static void main(String[] args) {
        Payable budi  = new PermanentEmployee("Budi", "EMP001", 3500000, 500000);
        Payable citra = new ContractEmployee("Citra", "EMP002", 3000000, 10);
        Payable andi  = new Freelancer("Andi", 150000, 20);

        double gajiBudi  = budi.calculatePay();
        double gajiCitra = citra.calculatePay();
        double gajiAndi  = andi.calculatePay();
        double totalGaji = gajiBudi + gajiCitra + gajiAndi;

        System.out.printf("Gaji Budi  : %.2f%n", gajiBudi);
        System.out.printf("Gaji Citra : %.2f%n", gajiCitra);
        System.out.printf("Gaji Andi  : %.2f%n", gajiAndi);
        System.out.printf("Total gaji : %.2f%n", totalGaji);
    }
}
