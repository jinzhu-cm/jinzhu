package ForDemo;

import java.util.Scanner;

public class ex11 {
    public static void main(String[] args) {
    /*
        数组的动态初始化：
        需求：键盘录入 5 个的整数，存入数组当中，并进行遍历

        动态初始化的格式：
            数据类型 [] 数组名 = new 数据类型 [数组的长度];

        一个循环，一个判断，只做一件事情
    */

    // 键盘录入 5 个的整数，存入数组当中，并进行遍历

    // 1. 创建数组
    int[] arr = new int[5];

    // 2.键盘录入
    Scanner sc = new Scanner(System.in);
    for (int i = 0; i < arr.length; i++) {
        System.out.println("请输入一个整数:");
        int num = sc.nextInt(); // 2
        // 把接收到的数据赋值给数组
        arr[i] = num;//2
    }

    // 3. 遍历数组
    for (int i = 0; i < arr.length; i++) {
        System.out.println(arr[i]);
    }
}

}
