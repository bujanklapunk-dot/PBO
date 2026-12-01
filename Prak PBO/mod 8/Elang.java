public class Elang extends Pet {
    private String jalan;

    public Elang(String nama, String suara, String Kesukaan, String jalan){
        super(nama, suara, Kesukaan);
        this.jalan = jalan;
    }

    public void setjalan(String jalan){
        this.jalan = jalan;
    }

    public String getjalan(){
        return jalan;
    }

    public void jalan(){
        System.out.println("Elang itu " + jalan);
    }

    public void displayInfo(){
        System.out.println("Nama: " + getNama());
        System.out.println("Suara: " + getSuara());
        System.out.println("Kesukaan: " + getKesukaan());
        System.out.println("Jalan: " + jalan);
    }


}
