public class KucingHitam extends Pet {
    private String warna;

    public KucingHitam(String nama, String suara, String Kesukaan, String Warna){
        super(nama, suara, Kesukaan);
        this.warna = warna;
    }

    public String getWarna(){
        return this.warna;
    }

    public void setWarna(String warna){
        this.warna = warna;
    }

    @Override 
    public String perilaku(){
        return "Kucing berperilaku nakal dan suka mencakar";
    }

    public void printInfoKucing(){
        System.out.println("Nama: " + getNama());
        System.out.println("Suara: " + getSuara());
        System.out.println("Kesukaan: " + getKesukaan());
        System.out.println("Warna: " + getWarna());
        System.out.println("Perilaku: " + perilaku());
    }
}
