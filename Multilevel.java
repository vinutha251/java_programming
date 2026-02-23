class A {
    void a() {
        System.out.println("hii");
    }
}

class B extends A {
    void b() {
        System.out.println("hello");
    }
}

class C extends B {
    void c() {
        System.out.println("hey");
    }
}

public class Multilevel {
    public static void main(String[] args) {
        C ob = new C();
        ob.a();
        ob.b();
        ob.c();
    }
}
 