public class JajarGenjang extends MethodAbstract{
    int alas = 24;
    int tinggi = 30;

    public double luas(){
        return alas * tinggi;
    }

    public double keliling(){
        return 2 * alas * tinggi;
    }

    public static void main(String[] args) {
        JajarGenjang JG = new JajarGenjang();
        System.out.println("luas jajar genjang: " +JG.luas());
        System.out.println("Keliling jajar Genjang: " + JG.keliling());
    }
}
