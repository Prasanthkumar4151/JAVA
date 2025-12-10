import javax.naming.PartialResultException;
import java.util.Scanner;

public class Arraymatrix {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter the row and column");
        int r= sc.nextInt();
        int c= sc.nextInt();
        int [][] arr=new int[r][c];
        System.out.println("enter the element:");
        for (int i=0;i<r;i++){
            for(int j=0;j<c;j++){
             arr[i][j]=sc.nextInt();
            }
            System.out.println();
        }
        for (int i=0;i<r;i++){
            for(int j=0;j<c;j++){
                System.out.print(arr[i][j]);
            }
            System.out.println();
        }
    }
}

//public class Arraymatrix {
//    public static void main(String[] args) {
//        int arr[][]={
//                {2,3,5},
//                {4,8,9},
//                {4,6,2}
//                };
//        for (int i=0;i<3;i++){
//            for(int j=0;j<3;j++){
//                System.out.print(arr[i][j]);
//            }
//            System.out.println();
//        }
//    }
//}
//235
//489
// 462