
class Car {

    String model;
    int speed;

    Car(String m, int s) {
        model = m;
        speed = s;
    }

    void display() {
        System.out.println("model: " + model);
        System.out.println("speed: " + speed);
    }

    public static void main(String[] args) {
        Car c = new Car("Toyota", 120);
        c.display();
    }
}
