public class Segitiga extends MethodAbstract{
    int alas = 23;
    int tinggi = 23;

    public double luas(){
        return 0.5 * alas * tinggi;
    }

    public double keliling(){
        return keliling();
    }

    public void hitungsegitiga(){
        System.out.println("luas segitiga: " + luas());
    }

    public static void main(String[] args) {
        Segitiga S = new Segitiga();
        S.hitungsegitiga();
    }
}
