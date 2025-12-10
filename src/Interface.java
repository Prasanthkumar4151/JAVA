import java.lang.Override;

public class Interface {
    public static void main(String[] args) {
        demo4 obj=new demo4();
        obj.greed();
    }
}
interface A12{
    void greed();
}
class demo4 implements A12{
    @Override
    public void greed() {
        System.out.println("interface in java");
    }
}
