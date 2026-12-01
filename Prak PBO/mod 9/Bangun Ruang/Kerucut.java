public class Kerucut extends HitungBangun{
    int jarijari = 14;
    int tinggi = 20;

    public double volume(){
        return (1.0 / 3.0) * Math.PI * Math.pow(jarijari, 2) * tinggi;
    }

    public double luasPermukaan(){
        return luasAlas() + luasSelimut();
    }

    public double luasAlas(){
        return Math.PI * Math.pow(jarijari, 2);
    }

    public double luasSelimut(){
        return Math.PI * jarijari * garisPelukis();
    }

    public double garisPelukis(){
        return Math.sqrt(Math.pow(jarijari, 2) + Math.pow(tinggi, 2));
    }

    public void HitungKerucut(){
        System.out.println("luas Permukaan: " + luasPermukaan());
        System.out.println("volume : " + volume());
    }

    public static void main(String[] args) {
          
    }
}
