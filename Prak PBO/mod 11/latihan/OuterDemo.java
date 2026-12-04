public class OuterDemo {
    int num;

    // inner class
    private class InnerDemo {
        private void print(){
            System.out.println("ini adalah inner class");
        }
    }

    //accsess method inner class dari method outer class

    void display_inner(){
        InnerDemo ID = new InnerDemo();
        ID.print();
    }
}
