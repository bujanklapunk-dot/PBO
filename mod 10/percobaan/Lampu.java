package percobaan;

public class Lampu {
    public int statusLampu;

    public void matikan() {
        if (statusLampu == 0){
            System.out.println("lampu sudah dalam kondisi mati");
        }else if (statusLampu ==1){
            statusLampu -= 1;
            System.out.println("lampu dimatikan");
        }
    }

    public void hidupkan() {
        if (statusLampu == 2){
            System.out.println("lampu sudah dalam kondisi menyala");
        }else {
            statusLampu = 2;
            System.out.println("lampu dinyalakan");
        }
    }

    public void Redupkan() {
        if (statusLampu ==1){
            System.out.println("lampu sudah dalam kondisi redup");
        }
        else{
            statusLampu = 1;
            System.out.println("lampu diredupkan");
        }   
    }

    public int setsaklar(int saklar){
        return statusLampu = saklar;
    }
}
