package homework;

import java.util.Scanner;

/**
 * homework 类 - 实现字符串反转功能
 * 功能：接收用户输入的"字符串 1/字符串 2"格式数据，分别反转两个字符串后输出
 */
public class homework {
    public static void main(String[] args) {
        // 创建 Scanner 对象用于接收键盘输入
        Scanner scanner = new Scanner(System.in);

        // 提示用户输入指定格式的字符串
        System.out.println("请输入格式为'字符串 1/字符串 2'的数据：");
        String input = scanner.nextLine();

        // 调用反转方法处理输入字符串
        String result = reverseString(input);
        // 输出处理后的结果
        System.out.println("输出结果为：" + result);

        // 关闭 scanner 释放资源
        scanner.close();
    }

    /**
     * 反转字符串方法 - 处理包含'/'分隔符的字符串
     * @param str 输入字符串，格式为"字符串 1/字符串 2"
     * @return 反转后的字符串，若格式错误则返回错误提示
     */
    public static String reverseString(String str) {
        // 验证输入是否为空或不包含分隔符'/'
        if (str == null || !str.contains("/")) {
            return "输入格式错误";
        }

        // 获取'/'字符的位置索引
        int splitIndex = str.indexOf('/');
        // 提取分隔符前后的两个子字符串
        String part1 = str.substring(0, splitIndex);
        String part2 = str.substring(splitIndex + 1);

        // 使用 StringBuilder 构建结果字符串，预设容量优化性能
        StringBuilder result = new StringBuilder(str.length());
        // 分别反转两个子字符串并拼接
        result.append(reverse(part1));
        result.append('/');
        result.append(reverse(part2));

        return result.toString();
    }

    /**
     * 字符串反转核心方法 - 使用双指针算法
     * @param str 待反转的字符串
     * @return 反转后的字符串
     */
    public static String reverse(String str) {
        // 边界条件检查：空字符串或长度为 0 直接返回
        if (str == null || str.length() == 0) {
            return str;
        }

        // 将字符串转换为字符数组便于操作
        char[] chars = str.toCharArray();
        // 初始化双指针：左指针指向开头，右指针指向末尾
        int left = 0;
        int right = chars.length - 1;

        // 双指针向中间移动，交换对应位置的字符
        while (left < right) {
            char temp = chars[left];
            chars[left] = chars[right];
            chars[right] = temp;
            left++;
            right--;
        }

        // 将交换后的字符数组转换回字符串并返回
        return new String(chars);
    }
}
