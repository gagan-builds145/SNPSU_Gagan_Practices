package Basics.Threads;

class Dhed implements Runnable {

    @Override
    public void run() {
        System.out.println("hi");
    }
}

class Gd implements Runnable {

    @Override
    public void run() {
        System.out.println("bye");
    }
}

public class Main {

    public static void main(String[] args) {

        Dhed d1 = new Dhed();
        Gd d2 = new Gd();

        Thread t1 = new Thread(d1);
        Thread t2 = new Thread(d2);

        t1.start();
        t2.start();
    }
}