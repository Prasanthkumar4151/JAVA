public class Override {
    public static void main(String[] args) {
        B4 obj=new B4();
        obj.mobile();

    }
}
class A4{
    public void mobile(){
        System.out.println("nokia");
    }
}
class B4 extends A4{
    public void mobile(){
        System.out.println("samsung");
    }

}
