public abstract class HitungBangun {
    public abstract double luasPermukaan();
    public abstract double volume();

    public double getluasPermukaan(){
        return luasPermukaan();
    }

    public double getvolume(){
        return volume();
    }
}
