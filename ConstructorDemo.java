
class ConstructorDemo {

    int id;
    String name;

    ConstructorDemo() {
        id = 0;
        name = "Default";
    }

    ConstructorDemo(int i, String n) {
        id = i;
        name = n;
    }

    void display() {
        System.out.println("ID:" + id + ",Name:" + name);
    }

    public static void main(String[] args) {
        ConstructorDemo obj1 = new ConstructorDemo();
        ConstructorDemo obj2 = new ConstructorDemo(101, "John");

        obj1.display();

        obj2.display();
    }

}
