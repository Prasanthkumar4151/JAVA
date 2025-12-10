public class interVari {
    public static void main(String[] args) {
     demoo obj=new demoo();
        System.out.println(obj.demo0(2,4));
        Vari.demo1();
    }
}
interface Vari{
    default int demo0(int a,int b){
        return a+b;
    }
    static void demo1(){
        System.out.println("static methods");
    }
}
class demoo implements Vari{

}

//interface Vari{
//    int a=3;
//    static int b=34;
//    final int c=12;
//}
//class demo37 implements Vari{
//
//}
//3
//34
//12