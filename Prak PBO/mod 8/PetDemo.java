public class PetDemo {
    public static void main(String[] args) {
        Pet pet1 = new Pet("Kucing", "Meow", "Makan ikan");
        Anjing anjing1 = new Anjing("Golden Retriever", "Tom", "GUK..GUk..", "Bermain bola");
        KucingHitam kucing1 = new KucingHitam("Kitty", "Meow", "Makan ikan", "Hitam");
        Elang elang1 = new Elang("Eagle", "Screech", "Makan daging", "melompat untuk berjalan lalu terbang");

        pet1.printInfo();
        anjing1.printInfoAnjing();
        kucing1.printInfoKucing();
        elang1.displayInfo();
    }
}
