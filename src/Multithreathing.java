public class Multithreathing {
    public static void main(String[] args) {
     Thread obj=new multi();
     obj.start();
     Thread obj1=new multi2();
     obj1.start();
    }
}
class multi extends Thread{
    public void run(){
        System.out.println("thread 1");
    }
}
class multi2 extends Thread{
    public void run(){
        System.out.println("thread 2");
    }
}
