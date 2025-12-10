import java.util.Scanner;
class company{
    public void emp(String name,int id,int salary){
        System.out.println("Emp name: "+name);
        System.out.println("Emp name: "+id);
        System.out.println("Emp salary: "+salary);

    }
    public void dep(String role,int id1){
        System.out.println("Dep role: "+role);
        System.out.println("Dep id: "+id1);
    }
}
public class usermethemp {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the employee details: ");
        company obj=new company();
        String name=sc.nextLine();
        int age= sc.nextInt();
        int salary= sc.nextInt();
        obj.emp(name,age,salary);
        System.out.println("enter the Dep details: ");
        String role=sc.nextLine();
        int id1=sc.nextInt();
        obj.dep(role,id1);
    }
}
