package abb;

import java.util.Scanner;

public class ex2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入一个三位数");
        int amm=sc.nextInt();
        int ge=amm%10;
        System.out.println(ge);
        int shi=amm/10%10;
        System.out.println(shi);
        int bai=amm/100%10;
        System.out.println(bai);

    }
}
