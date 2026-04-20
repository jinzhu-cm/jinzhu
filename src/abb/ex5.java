package abb;

import java.util.Scanner;

public class ex5 {
    public static void main(String[] args) {
        //键盘录入自己的身高
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入自己的身高");
        double height=sc.nextDouble();
        //键盘录入好基友的身高
        System.out.println("请输入好基友的身高");
        double hisheiht=sc.nextDouble();
        boolean result=height>=hisheiht;
        System.out.println(result);
    }
}
