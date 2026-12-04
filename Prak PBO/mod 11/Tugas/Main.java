public class Main {
    public static void main(String[] args) {
        NestedClass NC = new NestedClass();
        NestedClass.InnerClass IC = NC.new InnerClass();
        IC.display_nama();
    }
}
