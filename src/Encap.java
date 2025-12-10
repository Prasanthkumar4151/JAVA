public class Encap {
    public static void main(String[] args) {
        encp2 obj=new encp2();
        obj.setName("Ghost");
        obj.setAge(10);
        System.out.println(obj.getname()+" "+obj.getAge());

    }
}
class encp2{
    private String name="snow";
    private int age=22;
    public void setName(String name1){
        name=name1;
    }
    public void setAge(int age1){
        age=age1;
    }
    public String getname(){
        return name;
    }
    public int getAge(){
        return age;
    }
}
//public class Encap {
//    public static void main(String[] args) {
//        encp2 obj=new encp2();
//        System.out.println(obj.getname()+" "+obj.getAge());
//
//    }
//}
//class encp2{
//     private String name="snow";
//     private int age=22;
//     public String getname(){
//         return name;
//     }
//     public int getAge(){
//         return age;
//     }
//}
//snow 22