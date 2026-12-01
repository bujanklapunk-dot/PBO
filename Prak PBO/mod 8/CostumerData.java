import java.util.Date;

public class CostumerData {
    private String Nama;
    private String Alamat;
    private Date TanggalLahir;
    private String Pekerjaan;
    private double Gaji;

    public CostumerData(String Nama, String Alamat, Date TanggalLahir, String Pekerjaan, double Gaji){
            this.Nama = Nama;
            this.Alamat = Alamat;
            this.TanggalLahir = TanggalLahir;
            this.Pekerjaan = Pekerjaan;
            this.Gaji = Gaji;
    }

    public void setNama(String Nama){
        this.Nama = Nama;
    }

    public void setAlamat(String Alamat){
        this.Alamat = Alamat;
    }

    public void setTanggalLahir(Date TanggalLahir){
        this.TanggalLahir = TanggalLahir;
    }

    public void setPekerjaan(String Pekerjaan){
        this.Pekerjaan = Pekerjaan;
    }

    public void setGaji(double Gaji){
        this.Gaji = Gaji;
    }

    public String getNama(){
        return Nama;
    }

    public Date getTanggalLahir(){
        return TanggalLahir;
    }

    public String getAlamat(){
        return Alamat;
    }

    public Date TanggalLahir(){
        return TanggalLahir;
    }

    public String getPekerjaan(){
        return Pekerjaan;
    }

    public double getGaji(){
        return Gaji;
    }
}
