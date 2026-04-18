
public class AreaOverload {

    void area(double r) {
        System.out.println("Area of Circle:" + (3.14 * r * r));
    }

    void area(int l, int b) {
        System.out.println("Area of Rectangle:" + (l * b));
    }

    void area(double b, double h) {
        System.out.println("Area of Triangle:" + (0.5 * b * h));
    }

    public static void main(String[] args) {
        AreaOverload obj = new AreaOverload();
        obj.area(5.0);
        obj.area(4, 6);
        obj.area(5.0, 3.0);
    }
}
