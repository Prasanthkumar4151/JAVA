import java.util.Scanner;
public class leapyear {
    static void main() {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the year");
        int year= sc.nextInt();
        if(year%4==0 && year%100!=0 || year%400==0){
            System.out.println("it is leap year");
        }
        else{
            System.out.println("it not leap year");
        }
//        enter the year
//        1999
//        it not leap year
    }
}
