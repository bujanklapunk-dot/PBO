public class Mamalia implements ActivityAnimal{

    public void eat(){
        System.out.println("Mammal Eats");
    }

    public void travel(){
        System.out.println("Mammal Travel");
    }

    public int noOflegs(){
        return 0;
    }

    public static void main(String[] args) {
        Mamalia m = new Mamalia();
        m.eat();
        m.travel();
    }
 
}