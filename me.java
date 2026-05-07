package hai;
interface Animal {
    void sound();
}
class Cat implements Animal {
    public void sound() {
        System.out.println("Cat says Meow");
    }
}
public class me {
    public static void main(String[] args) {
        Cat c = new Cat();
        c.sound();
    }
}