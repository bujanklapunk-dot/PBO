public class Kendaraan{
    private String Merk;
    private String Jenis;
    private double Harga;
    private int Jumlah;

    public Kendaraan(){
        this.Merk = Merk;
        this.Jenis = Jenis;
        this.Harga = Harga;
        this.Jumlah = Jumlah;
    }

    public void setMerk(String Merk){
        this.Merk = Merk;
    }

    public void SetJenis(String Jenis){
        this.Jenis = Jenis;
    }

    public void setHarga(double Harga){
        this.Harga = Harga;
    }

    public void setJumlah(int Jumlah){
        this.Jumlah = Jumlah;
    }

    public String getMerk(){
        return Merk;
    }

    public String getJenis(){
        return Jenis;   
    }

    public double getHarga(){
        return Harga;
    }

    public int getJumlah(){
        return Jumlah;
    }
        
    public void JumlahItem(){
        System.out.println(Jumlah + Harga);
    }

}
