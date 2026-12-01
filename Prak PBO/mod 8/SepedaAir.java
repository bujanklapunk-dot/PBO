public class SepedaAir extends Sepeda {
    void run(){
        System.out.println("hanya bisa berjalan di air");
    } 

    public static void main(String[] args) {
        SepedaAir s = new SepedaAir();
        s.run();
    }
}
