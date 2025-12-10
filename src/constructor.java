class person2{
    String name1;int age1;
    person2(String name,int age){
        name1=name;
        age1=age;
    }
    public void details(){
        System.out.println(name1+" "+age1);
    }
}
public class constructor {
    public static void main(String[] args){
        person2 obj=new person2("prasanth",22);
        obj.details();
    }
}

//class A{
//    A(){
//        System.out.println("hello");
//    }
//    A(int a){
//        System.out.println(a);
//    }
//    A(int a,int b){
//        System.out.println(a+" "+b);
//    }
//}
//public class constructor {
//    public static void main(String[] args){
//        A obj=new A();
//        A obj1=new A(3);
//        A obj2=new A(2, 2);
//    }
//}
//hello
//3
//        2 2









//class A{
//    A(){
//        System.out.println("hello");
//    }
//}
//public class constructor {
//    public static void main(String[] args){
//     A obj=new A();
//    }
//}

//hello