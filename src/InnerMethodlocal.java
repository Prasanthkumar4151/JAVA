public class InnerMethodlocal {
    public static void main(String[] args) {
     Outer4 obj=new Outer4();
     obj.demo4();
    }
}
class Outer4
{
    void demo4()
        {
        class Inner
        {
            void demo5()
            {
                System.out.println("Model local inner class ");
            }
        }
        Inner obj=new Inner();
        obj.demo5();
    }
}
