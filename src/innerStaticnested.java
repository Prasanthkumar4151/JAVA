public class innerStaticnested {
    public static void main(String[] args) {
        Outer6.inner5 obj=new Outer6.inner5();
        obj.demo99();
    }
}
class Outer6{
    static class inner5{
        void demo99(){
            System.out.println("Static nested class");
        }
    }
}
