public class TurunanAbstract extends Abstract{
    int x;
    public TurunanAbstract(int a, int b, int c){
        super(a,b,c);
        x= a+b+c;
    }

    public void printX(){
        System.out.println(x);
    }

    public static void main(String[] args) {
        TurunanAbstract TA = new TurunanAbstract(2,5,8);
        TA.printX();
        System.out.println(TA.kali());
    }
}
