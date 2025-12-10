class dog{
    String name="ghost";
    int age=12;
    String colour="white";
}
class cat{
    String name="Tom";
    int age=4;
    String colour="blue";
}
public class oops {
    static void main(String[] args) {
        dog obj=new dog();
        cat obj1=new cat();
        System.out.println("name: "+obj.name+" "+"age: "+obj.age+" "+"colour: "+obj.colour);
        System.out.println("name: "+obj1.name+" "+"age: "+obj1.age+" "+"colour: "+obj1.colour);
    }
}
//class college{
//    String name="Prasanth";
//    long num=9566739968L;
//    int age=22;
//    String college="KSR ";
//    String department="ece";
//    float cgpa=8.22f;
//}
//public class oops {
//    static void main(String[] args) {
//        college obj=new college();
//        System.out.println("name: "+obj.name);
//        System.out.println("num: "+obj.num);
//        System.out.println("age:"+obj.age);
//        System.out.println("college:"+obj.college);
//        System.out.println("department:"+obj.department);
//        System.out.println("cpga:"+obj.cgpa);
//    }
//}
//name: Prasanth
//num: 9566739968
//age:22
//college:KSR
//department:ece
//cpga:8.22

//class dog{
//    String name="ghost";
//    int age=12;
//    String colour="white";
//}
//public class oops {
//    static void main(String[] args) {
//        dog obj=new dog();
//        dog obj1=new dog();
//        System.out.println("name: "+obj.name+" "+"age: "+obj.age+" "+"colour: "+obj.colour);
//    }
//}

//name: ghost age: 12 colour: white