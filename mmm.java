package multilevel;
class Grandfather {
    void land() {
        System.out.println("Grandfather owns land");
    }
}
class Father extends Grandfather {
    void bike() {
        System.out.println("Father owns bike");
    }
}
class Son extends Father {
    void mobile() {
        System.out.println("Son owns mobile");
    }
}
public class mmm {
    public static void main(String[] args) {
        Son s = new Son();
        s.land();
        s.bike();
        s.mobile();
    }
}