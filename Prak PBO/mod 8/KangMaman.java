import java.sql.Date;

public class KangMaman extends CostumerData {
    private String JenisKelamin;

    public KangMaman(String Nama, String Alamat, Date TanggalLahir, String Pekerjaan, double Gaji, String JenisKelamin){
        super(Nama, Alamat, TanggalLahir, Pekerjaan, Gaji);
        this.JenisKelamin = JenisKelamin;
    }

    public void setJenisKelamin(String JenisKelamin){
        this.JenisKelamin = JenisKelamin;
    }

    public String getJenisKelamin(){
        return JenisKelamin;
    }

    public void TampilkanInfo(){
        System.out.println("==== DATA COSTUMER ====");
        System.out.println("");
        System.out.println("Nama: " + getNama());
        System.out.println("Alamat" + getAlamat());
        System.out.println("Tanggal Lahir:" + getTanggalLahir());
        System.out.println("Pekerjaan: " + getPekerjaan());
        System.out.println("Gaji Yang Diperoleh: " + getGaji());
        System.out.println("Jenis Kelamin: "+ getJenisKelamin());
        System.out.println("");
        System.out.println("==== TerimaKasih ====");
    }
}
