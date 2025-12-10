public class inner22 {
    public static void main(String[] args) {
        Outer1 obj=new Outer1();
        Outer1.Inner1 obj1=obj.new Inner1();
        System.out.println(obj1.getvalue());
    }
}
class Outer1{
    private int age=22;
    public class Inner1
    {
    int getvalue()
    {
        return age;
    }
    }
}
