// Kontrak: semua yang bisa dihitung bayarannya
interface Payable {
    double calculatePay(); // otomatis public abstract
}

// Kontrak: semua yang wajib dikenai pajak
interface Taxable {
    double TAX_RATE = 0.05; // otomatis public static final
    double calculateTax();
}

// Induk class untuk PermanentEmployee dan ContractEmployee
abstract class Employee implements Payable {
    private String name;
    private String id;
    private double baseSalary;

    public Employee(String name, String id, double baseSalary) {
        this.name = name;
        this.id = id;
        this.baseSalary = baseSalary;
    }

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public double getBaseSalary() {
        return baseSalary;
    }

    // Concrete method: perilaku sama untuk semua karyawan
    public void displayInfo() {
        System.out.println("ID   : " + id);
        System.out.println("Name : " + name);
        System.out.printf("Base : %.2f%n", baseSalary);
    }

    // calculatePay() dari interface Payable otomatis diteruskan ke subclass
}

