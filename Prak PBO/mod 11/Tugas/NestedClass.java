public class NestedClass{
    String nama = "Muhammad Habiburrahman Al Muttaqin";
    String NIM = "L200250022";

    public void PrintNama(){
        System.out.println("===== Data Diri =====");
        System.out.println("nama: " + nama);
        System.out.println("NIM: " + NIM);
    }

    static class NestedStaticClass{
        static String Jurusan = "Informatika";
        void cetakjurusan(){
            System.out.println("Jurusan: " + Jurusan);
            System.out.println("=== Sekian terima Gaji ===");
        }
    }

    class InnerClass{
        void display_nama(){
            NestedClass NC = new NestedClass();
            NC.PrintNama();
            NestedClass.NestedStaticClass NSC = new NestedClass.NestedStaticClass();
            NSC.cetakjurusan();
        }
    }
}