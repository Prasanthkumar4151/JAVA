class dog1{
    String color;
    dog1(String color){
        this.color=color;
    }
    public void ddetails(){
        System.out.println(color);
    }
}
class babydog extends dog1{
    String name;
    babydog(String name,String color){
        super(color);
        this.name=name;
    }
    public void bdetails(){
        System.out.println("Name: "+name+" ,"+"Color: "+color);
    }
}

public class Inheritance {
    public static void main(String[] args) {
        babydog obj=new babydog("Ghost","white");
        obj.bdetails();
    }
}


//class A1{
//    public void demo1()
//    {
//        System.out.println("hello parent");
//    }
//    class B1 extends A1
//    {
//        public void demo2()
//        {
//            System.out.println("hello child and parent");
//        }
//    }
//}
//public class Inheritance {
//    public static void main(String[] args) {
//        B1 obj=new B1();
//        obj.demo2();
//        obj.demo1();
//
//    }
//}
