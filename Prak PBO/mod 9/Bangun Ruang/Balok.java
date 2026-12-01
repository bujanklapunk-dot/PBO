public class Balok extends HitungBangun{
    public int panjang = 2;
    public int lebar = 3;
    public int tinggi = 5;

    public double volume(){
        return panjang * lebar * tinggi;
    }

    public double luasPermukaan(){
        return 2 * ((panjang * lebar) + (panjang * tinggi) + (lebar * tinggi));
    }

    public void hitung(){
        System.out.println("luas permukaan: " + luasPermukaan());
        System.out.println("volume: " + volume());
    }

    public static void main(String[] args) {
        
    }

}
