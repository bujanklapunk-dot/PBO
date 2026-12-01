public class Bola extends HitungBangun{
    int jarijari = 15;

    public double volume(){
        return (4.0 / 3.0) * Math.PI * Math.pow(jarijari, 3);
    }

    public double luasPermukaan(){
        return 4 * Math.PI * Math.pow(jarijari, 2);
    }

    public void hitungBola(){
        System.out.println("luas Permukaan: " + luasPermukaan());
        System.out.println("volume: " + volume());
    }
}
