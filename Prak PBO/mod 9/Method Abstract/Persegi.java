public class Persegi extends MethodAbstract{
    int sisi=4;
    
    public double luas(){
        return sisi*sisi;
    }

    public double keliling(){
        return 4*sisi;
    }

    public static void main(String[] args) {
        Persegi P = new Persegi();
        System.out.println("keliling :" + P.getkeliling());
        System.out.println("Luas :" + P.getluas()); 
    }
}
