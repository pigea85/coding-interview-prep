package multithreading;


class MyThread extends Thread{
    public void run(){
        for(int i=0;i<5;i++){
            System.out.println("Child Thread");
        }
    }
}

public class ThreadDemo {
    public static void main(String[] args) throws InterruptedException {
        MyThread t = new MyThread();
        t.start();
        for(int i=0;i<5;i++){
//            t.join();
            System.out.println("Main Thread");
//            Thread.sleep(1000);
        }
    }
}
//class MyThread extends Thread {
//
//    MyThread(String name, int priority) {
//        super(name);
//        setPriority(priority);
//    }
//
//    @Override
//    public void run() {
//        for(int i=0;i<5;i++) {
//            System.out.println(
//                    Thread.currentThread().getName()
//            );
//        }
//    }
//}
//
//public class ThreadDemo {
//
//    public static void main(String[] args) {
//
//        MyThread t1 =
//                new MyThread("HIGH",10);
//
//        MyThread t2 =
//                new MyThread("LOW",1);
//
//        t1.start();
//        t2.start();
//    }
//}