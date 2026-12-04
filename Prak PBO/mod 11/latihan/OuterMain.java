public class OuterMain {
    public static void main(String[] args) {
        OuterDemo2 OD2 = new OuterDemo2();
        OuterDemo2.InnerDemo2 ID2 = OD2.new InnerDemo2();
        System.out.println("nilai dari inner class : " + ID2.getNum());
    }
}
