package abb;

import java.util.Scanner;

public class ex6 {
    public static void main(String[]args){
        //键盘录入一个三位数，是否能被三整除
        Scanner sc=new Scanner(System.in);
        System.out.println("请输入一个三位数");
        int num =sc.nextInt();
        //拆分
        int ge=num%10;
        int shi=num/10%10;
        int bai=num/100%10;
        int result = ge+shi+bai;
        boolean number=result%3==0;
        System.out.println(number);

    }
}
