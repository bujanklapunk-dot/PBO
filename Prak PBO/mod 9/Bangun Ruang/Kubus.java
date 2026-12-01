public class Kubus extends HitungBangun{
    int sisi = 6 ;

    public double volume(){
        return sisi * sisi * sisi;
    }

    public double luasPermukaan(){
        return 6 * sisi;
    }

    public void hitungKubus(){
        System.out.println("luas permukaan: " + luasPermukaan());
        System.out.println("volume: " + volume());
    }

    public static void main(String[] args) {
        
    }
}
