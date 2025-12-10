import java.util.Scanner;

public class pattern {
    static void main(String[] args) {
        int n=5;
        for (int i=1;i<=n;i++)
        {
            for (int j=n;j>i;j--)
            {
                System.out.print(" ");
            }
            for (int k=1;k<=i;k++)
            {
                System.out.print("*");
            }
            System.out.println();
        }
//        int n=5;
//        for (int i = n; i>=1; i--) {
//            for (int j = 1; j<=i; j++)
//            {
//                if (i == n || i==j || j==1 )
//                {
//                    System.out.print("*");
//                }
//                else
//                {
//                    System.out.print(" ");
//                }
//
//            }System.out.println();
//        }
//*****
//*  *
//* *
//**
//*
    }
}

//        int n=5;
//        for (int i = 1; i<=n; i++) {
//            for (int j = 1; j<=i; j++)
//            {
//                if (i == n || i==j || j==1 )
//                {
//                    System.out.print("*");
//                }
//                else
//                {
//                    System.out.print(" ");
//                }
//
//            }System.out.println();
//        }
//    }
//*
//**
//* *
//*  *
//*****


//        for(int i=5;i>=1;i--){
//            for(int j=5;j>i;j--){
//                System.out.print(" ");
//            }
//            for(int k=1;k<=2*i-1;k++){
//                System.out.print("*");
//            }
//            System.out.println();
//        }
//*********
// *******
//  *****
//   ***
//    *

//        int n=4;
//        for(int row=1;row<=n;row++){
//            for(int col=1;col<=n;col++){
//                if(row==1 || row==n || col==1 || col==n)
//                {
//                    System.out.print("*");
//                }
//                else {
//                    System.out.print(" ");
//                }
//            }
//            System.out.println( );
//        }
//****
//*  *
//*  *
//****


//        int n=1;
//        for(int row=1;row<=4;row++){
//            for(int col=1;col<=row;col++){
//                System.out.print(n+" ");
//                n++;
//            }
//            System.out.println( );
//        }
//        1
//        2 3
//        4 5 6
//        7 8 9 10

//        Scanner sc=new Scanner(System.in);
//        int n= sc.nextInt();
//        for(int row=1;row<=n;row++){
//            for(int col=1;col<=n;col++){
//                System.out.print("*");
//            }
//            System.out.println( );
//        }

