public class OuterDemo2 {
    private int num = 22;
    public class InnerDemo2{
        public int getNum(){
            System.out.println("ini adalah output dari inner class");
            return num;
        }
    }
}
