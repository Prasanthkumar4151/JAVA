public class Abstract {
    public static void main(String[] args) {
      dd obj=new dd();
      obj.d1("Prasanth",20);
    }
}
abstract class demo{
    abstract void d1(String name,int age);
}
class dd extends demo{
    void d1(String name,int age){
        System.out.println(name+" "+age);
    }
}
//public class Abstract {
//    public static void main(String[] args) {
//        d1 obj=new d1();
//        obj.m1();
//        obj.m2();
//    }
//}
//abstract class demo {
//    abstract void m1();
//    abstract void m2();
//}
//class d1 extends demo{
//    void m1(){
//        System.out.println("sdfgh");
//    }
//    void m2(){
//        System.out.println("dfgh");
//    }
//}
//sdfgh
//dfgh