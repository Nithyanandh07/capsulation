package inheritance;
class Person {
    void work() {
        System.out.println("Person is working");
    }
}
class Teacher extends Person {
    void teach() {
        System.out.println("Teacher teaches students");
    }
}

public class inher{
    public static void main(String[] args) {
        Teacher t = new Teacher();
       t.work();
        t.teach();
    }
}