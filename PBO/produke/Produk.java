public class Produk {
    String nama;
    double price;

    public void setHarga(double price) {
        if (price <= 1000){
            System.out.println("duote kurang bolooo");
            this.price = 1000;
        }
        else {
            this.price = price;
        }
    }
    
    public void setnama(String nama){
        this.nama = nama;
    }

    public String getnama(){
        return nama;
    }

    public double getHarga(){
        return price;
    }

    public static void main(String[] args) {
        Produk p1 = new Produk();
        p1.setnama("kacang");
        p1.setHarga(500);
        System.out.println("======== produk 1 ========");
        System.out.println("Nama: " + p1.getnama());
        System.out.println("Harga: " + p1.getHarga());
    }

}
