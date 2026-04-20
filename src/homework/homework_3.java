package homework;

import java.util.Scanner;

public class homework_3 {
    public static void main(String[] args) {
        // 创建 Scanner 对象用于接收键盘输入
        Scanner scanner = new Scanner(System.in);

        // 无限循环，直到用户输入 0 退出
        while (true) {
            System.out.print("请输入要显示的斐波那契数列项数（输入 0 退出）：");
            int n = scanner.nextInt();

            // 判断是否退出程序
            if (n == 0) {
                System.out.println("程序结束！");
                break;
            }

            // 初始化斐波那契数列的前两项
            int a = 0, b = 1;

            // 循环输出指定项数的斐波那契数列
            for (int i = 0; i < n; i++) {
                System.out.print(a + " ");
                // 计算下一项的值
                int next = a + b;
                a = b;
                b = next;
            }
            System.out.println();
        }

        // 关闭 Scanner 资源
        scanner.close();
    }
}
