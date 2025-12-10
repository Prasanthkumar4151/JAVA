public class Overloading {
    public static void main(String[] args) {
        src obj=new src();
        System.out.println("s "+obj.area(3));
        System.out.println("r "+obj.area(3,5));
        System.out.println("A "+obj.area(.3));
    }
}
class src{
    public int area(int s){
        return s*s;
    }
    public int area(int l,int b){
        return l*b;
    }
    public double area(double r){
        return 3.14*r*r;
    }
}
//public class Overloading {
//    public static void main(String[] args) {
//        Java0 obj= new Java0();
//        obj.add(2,4);
//        obj.add(9,5,1);
//    }
//}
//class Java0{
//    public void add(int a,int b){
//        System.out.println(a+b);
//    }
//    public void add(int a,int b,int c){
//        System.out.println(a+b+c);
//    }
//}
//
//6
//15