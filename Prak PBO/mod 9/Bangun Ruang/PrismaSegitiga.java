public class PrismaSegitiga extends HitungBangun{
    private double alas = 8;
    private double tinggiSegitiga = 6;
    private double sisiA = 2;
    private double sisiB = 3;
    private double sisiC = 2;
    private double tinggiPrisma = 14;

    public double luasAlas(){
        return 0.5 * alas * tinggiSegitiga;
    }

    public double kelilingAlas(){
        return sisiA + sisiB + sisiC;
    }

    public double volume(){
        return luasAlas() * tinggiPrisma;
    }

    public double luasPermukaan(){
        return (2 * luasAlas()) + (kelilingAlas() * tinggiPrisma);
    }

    public void HitungSegitiga(){
        System.out.println("luas Permukaan: " + luasPermukaan());
        System.out.println("volume: " + volume());
    }
}
