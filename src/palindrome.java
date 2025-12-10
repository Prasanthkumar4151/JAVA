import java.util.Scanner;

public class palindrome {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the value");
        int num=sc.nextInt();
        int sum=0;
        for(int i=0;i<=num;i++){
            sum+=i;
        }
        System.out.println("sum is:"+sum);
    }
}
//        Scanner sc=new Scanner(System.in);
//        System.out.println("enter the value");
//        int num= sc.nextInt();
//        int n=num;
//        int r=0;
//        while(num!=0)
//        {
//            int a=num%10;
//            r=r*10+a;
//            num=num/10;
//        }
//        if (n == r) {
//            System.out.println(n+" it is palindrome");
//        }else{
//            System.out.println(n+" it is not a palindrome");
//        }
//    }
//}
//909
//        909 it is palindrome