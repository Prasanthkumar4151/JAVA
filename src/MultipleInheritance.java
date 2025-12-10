
public class MultipleInheritance {
    public static void main(String[] args) {
        C a = new C();
        a.m1();
        a.m2();
        a.m3();
    }
}
class A{
    public void m1()
    {
        System.out.println("I am a grand parent");
    }
}
class B extends A{
    public void m2()
    {
        System.out.println("iam a parent");
    }
}
class C extends B
{
    public void m3()
    {
        System.out.println("Im a children");
    }
}
