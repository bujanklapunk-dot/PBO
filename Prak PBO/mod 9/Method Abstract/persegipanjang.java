public class persegipanjang {
    int panjang = 19;
    int lebar = 20;

    public double luas(){
        return panjang * lebar;
    }

    public double keliling(){
        return 2*panjang + 2*lebar;
    }

    public static void main(String[] args) {
        persegipanjang pp = new persegipanjang();
        System.out.println("luas persegi panjang: " + pp.luas());
        System.out.println("keliling persegi panjang: "+ pp.keliling());
    }
}
