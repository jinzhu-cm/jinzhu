package abb;

import java.util.Scanner;

public class ex7 {
    public static void main(String[]args){
        System.out.println("请问充值多少？");
        int[]m={50000,20000,10000,5000,3000,2000,1000};
        int[]n={15000,6000,2500,1300,700,500,200};
        int sum=new Scanner(System.in).nextInt();
        int all=sum;
        for(int i=0;i<m.length;i++)
            if(sum>=m[i]){all=sum+n[i];break;}

        System.out.println("总余额："+all);
    }
}
