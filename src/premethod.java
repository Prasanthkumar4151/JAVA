class java{
    public void greed(){  //method declaration
        System.out.println(" hello develpor");
    }
    public int add(int a,int b){
        return a+b;
    }
}
public class premethod {
    public static void main(String[] args){
        java obj=new java();
        obj.greed();
        int r=obj.add(4,1);
        System.out.println(r);
    }
}
//class java{
//    public void greed(){  //method declaration
//        System.out.println(" hello develpor");
//    }
//}
//public class premethod {
//    public static void main(String[] args){
//        java obj=new java();
//        obj.greed();
//    }
//}
//hello develpor