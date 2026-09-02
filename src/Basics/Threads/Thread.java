package Basics.Threads;


 class Threads extends Thread{
    @Override
    public void run(){
        System.out.println("running");
    }

    static void main() {
        Threads t1 = new Threads();
        t1.start();
    }
}
