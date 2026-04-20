package abb;

import java.util.Scanner;

public class ex4 {
    public static void main(String[] args) {
        //键盘录入一个字符

        Scanner sc= new Scanner(System.in);
        //定义一个字符变量
        char c = sc.next().charAt(0);
        //转换字符
        char cc = (char) (c + 32);
        System.out.println(cc);
    }
}
