public class Pet {
    private String nama;
    private String suara;
    private String Kesukaan;

    public Pet(String nama, String suara, String Kesukaan){
        this.nama = nama;
        this.suara = suara;
        this.Kesukaan = Kesukaan;
    }

    public String perilaku(){
        return "hewan berperilaku sopan baik dan ramah";
    }

       public void setkesukaan(String Kesukaan){
        this.Kesukaan = Kesukaan;
    }

    public void setSuara(String suara){
        this.suara = suara;
    }

    public void setNama(String nama){
        this.nama = nama;
    }

    public String getKesukaan(){
        return this.Kesukaan;
    }

    public String getSuara(){
        return this.suara;
    }

    public String getNama(){
        return this.nama;
    }

    public void printInfo(){
        System.out.println("Nama: " + getNama());
        System.out.println("Suara: " + getSuara());
        System.out.println("Kesukaan: " + getKesukaan());
    }

}
