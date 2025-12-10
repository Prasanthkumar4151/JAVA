import java.util.Scanner;

public class switch0 {
    static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println(" enter the marks 1 to 100");
        int m= sc.nextInt();
        switch (m)
        {
            case 90 :
                System.out.println("A grade");
                break;
            case 80 :
                System.out.println("B grade");
                break;
            case 70 :
                System.out.println("C grade");
                break;
            case 60 :
                System.out.println("D grade");
                break;
            default:
                System.out.println("fail");
        }
//              [days -switch]
//        System.out.println("enter the 1 to 7");
//        int day = sc.nextInt();
//        switch (day)
//        {
//            case 1:
//                System.out.println("monday");
//                break;
//            case 2:
//                System.out.println("tuesday");
//                break;
//            case 3:
//                System.out.println("wednesday");
//                break;
//            case 4:
//                System.out.println("thursday");
//                break;
//            case 5:
//                System.out.println("friday");
//                break;
//            case 6:
//                System.out.println("saturday");
//                break;
//            case 7:
//                System.out.println("sunday");
//                break;
//            default :
//                    System.out.println("inavalid day");
//        }
    }
}
