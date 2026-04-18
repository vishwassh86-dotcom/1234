public class Person {

    String name = "Bob";
}

class Student extends Person {

    int roll = 101;


    public static void main(String[] args) {
        Student s = new Student();
        s.display();
    }
        void display() {
        System.out.println("Name: " + name);
        System.out.println("Roll No: " + roll);
    }

}
 