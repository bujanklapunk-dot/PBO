public class lingkaran extends MethodAbstract {
    double jarijari = 14;

    public double luas(){
      return Math.PI * jarijari * jarijari;
    }

    public double keliling(){
        return 2 * Math.PI * jarijari;
    }

    public double diameter(){
        return 2 * jarijari;
    }

    public void hasilhitung(){
        System.out.println("luas lingkaran: " + luas());
        System.out.println("Keliling lingkaran: " + keliling());
        System.out.println("diameter lingkaran: " + diameter());
    }

    public static void main(String[] args) {
        lingkaran L = new lingkaran();
        L.hasilhitung();
    }
    
}
