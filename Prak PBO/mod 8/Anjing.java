public class Anjing extends Pet {
    private String ras;

    public Anjing(String ras, String nama, String suara, String Kesukaan){
        super(nama, suara, Kesukaan);
        this.ras = ras;
    }

    public String getRas(){
        return this.ras;
    }

    @Override
    public String perilaku(){
        return "Anjing berperilaku setia dan suka bermain";
    }

    public void printInfoAnjing(){
        System.out.println("Nama: " + getNama());
        System.out.println("Suara: " + getSuara());
        System.out.println("Kesukaan: " + getKesukaan());
        System.out.println("Ras: " + getRas());
        System.out.println("Perilaku: " + perilaku());
    }
}
