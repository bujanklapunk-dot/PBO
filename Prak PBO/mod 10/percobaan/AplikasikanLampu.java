package percobaan;
import java.util.Scanner;

public class AplikasikanLampu {
    public static void main(String[] args) {
        Lampu lampu = new Lampu();
        Scanner sc = new Scanner(System.in);
        lampu.statusLampu = lampu.setsaklar(0);
        System.out.println("2. Nyalakan Lampu");
        System.out.println("1. Redupkan Lampu");
        System.out.println("0. Matikan Lampu");
        System.out.println("Status Lampu : " + lampu.statusLampu + "\nKetikkan: ");
        

    if(lampu.setsaklar(sc.nextInt())==0){
        lampu.matikan();
        }
    else if(lampu.setsaklar(sc.nextInt())==1){
        lampu.Redupkan();
        }
    else{
        lampu.hidupkan();
        }

    sc.close();
    }
}
