package abb;
import java.util.Scanner;

public class try1 {
        // 提取BMI计算逻辑为独立方法（高内聚）
        private static double calculateBMI(double height, double weight) {
            return weight / (height * height);
        }

        // 提取BMI判断逻辑为独立方法，返回格式化的状态信息
        private static String getBMIStatus(double bmi) {
            if (bmi < 18.5) {
                return "消瘦||健康风险：部分增加";
            } else if (bmi <= 23.9) { // 利用else if的短路特性，省略重复条件
                return "正常||健康风险：正常";
            } else if (bmi <= 26.9) {
                return "偏胖||健康风险：增加";
            } else if (bmi <= 29.9) {
                return "肥胖||健康风险：中度增加";
            } else if (bmi >= 30) {
                return "严重肥胖||健康风险：严重增加";
            } else {
                return "输入异常";
            }
        }

        public static void main(String[] args) {
            // 只创建一个Scanner对象（避免资源浪费）
            Scanner scanner = new Scanner(System.in);

            // 友好的输入提示 + 合法性校验
            System.out.println("=== BMI健康指数计算器 ===");
            System.out.print("请输入身高（米，例如1.75）：");
            double height = scanner.nextDouble();
            if (height <= 0 || height > 3) { // 校验身高合理性
                System.out.println("输入错误：身高需大于0且不超过3米！");
                scanner.close();
                return;
            }

            System.out.print("请输入体重（千克，例如65）：");
            double weight = scanner.nextDouble();
            if (weight <= 0 || weight > 500) { // 校验体重合理性
                System.out.println("输入错误：体重需大于0且不超过500千克！");
                scanner.close();
                return;
            }

            // 核心计算 + 结果输出
            double bmi = calculateBMI(height, weight);
            String status = getBMIStatus(bmi);
            // 格式化输出，保留2位小数更直观
            System.out.printf("您的BMI指数为：%.2f%n", bmi);
            System.out.println("身体状态：" + status);

            scanner.close(); // 关闭资源，避免内存泄漏
        }
}

