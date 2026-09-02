package Basics.Threads;

class Multithread extends Threads {
    private String threadname;

    public  Multithread(String name){
        this.threadname = name;
    }

    @Override
    public void run() {
        for(int i=1;i<=5;i++){
            System.out.println(threadname + " : "+ i);
        }
    }

    static void main(String[] args) {
        Multithread t1 = new Multithread("thread 1");
        Multithread t2 = new Multithread("thread 2");

        t1.start();
        t2.start();
    }
}
