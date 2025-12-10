import java.util.Scanner;

public class armstrong {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the num");
        int num= sc.nextInt();
        int count =0;
        while (num!=0){
            num=num/10;
            count++;
        }
        System.out.println("count is: "+count);
    }
}
//        Scanner sc=new Scanner(System.in);
//        System.out.println("enter the num");
//        int num=sc.nextInt();
//        int n=num;
//        int r=0;
//        while(num!=0){
//            int a=num%10;
//            r=r+a*a*a;
//            num/=10;
//        }
//        if(r==n){
//            System.out.println(n+" it is armstrong");
//        }
//        else{
//            System.out.println(n+" it is not armstrong");
//        }
//    }
//}
//enter the num
//153
//        153 it is armstrong
