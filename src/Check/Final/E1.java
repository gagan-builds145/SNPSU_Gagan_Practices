package Check.Final;

public class E1 {
    static void main() {

        final int a = 1;
        System.out.println("Age:" + a);
    }
}
class A{
    final void D(){
        System.out.println("A");
    }
}
final class B extends A{
    static void main(String[] args) {
        A E1 = new B();
        E1.D();

    }

}