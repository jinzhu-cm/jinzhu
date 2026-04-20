package abb;

import java.util.Scanner;
//shishi
public class ex3 {
    public static void main(String[] args) {

        //定义变量记录秒数
//        int seconds = 7683;
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入秒数");
        int seconds=sc.nextInt();
        //获取小时数
        int hours = seconds / 3600;
        System.out.println(hours);
        //获取分钟数
        int min=seconds%3600/60;
        System.out.println(min);
        //获取秒数
        int second=seconds%3600%60;
        System.out.println(second);
    }
}
