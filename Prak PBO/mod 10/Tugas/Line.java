package Tugas;

public class Line implements Relation{
    double X1, X2, Y1, Y2;

    public Line() {
        X1 = 0;
        X2 = 0;
        Y1 = 0;
        Y2 = 0;
    }

    public double getLength(){
        double dx = Y1 - X1;
        double dy = X2 - Y2;
        return Math.sqrt(dx*dx + dy*dy);
    }

    public boolean isGreater(Object a, Object b){
        Line l1 = (Line) a;
        Line l2 = (Line) b;
        return l1.getLength() > l2.getLength();
    }

    public boolean isLess(Object a, Object b){
        Line l1 = (Line) a;
        Line l2 = (Line) b;
        return l1.getLength() < l2.getLength();
    }

    public boolean isEqual(Object a, Object b){
        Line l1 = (Line) a;
        Line l2 = (Line) b;
        return l1.getLength() == l2.getLength();
    }

    
}
