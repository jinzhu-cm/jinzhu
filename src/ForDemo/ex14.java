package ForDemo;

import java.util.Random;

public class ex14 {
    public static void main(String[] args) {
        //1.创建一个长度为6的数组，0索引统计弃票的人数，1-5索引统计投票的次数
        int[] arr = new int[6];

        //2.循环1000次，模拟投票
        //0：弃票
        //1：一号
        //2：二号
        //3：三号
        //4：四号
        //5：五号
        Random r =new Random();
        for (int i = 0; i < 1000; i++) {
            //生成投票数据0~5
            int vote = r.nextInt(6);
//      vote:含义一：投票的数据
//           含义二：投票的索引
            arr[vote]++;
        }
            //3.统计每个候选人的票数和得票率
        for (int i = 1; i < arr.length; i++) {
            System.out.println("第" + i + "号候选人的票数是：" + arr[i]+"，得票率是：" + arr[i]*1.0/1000*100 + "%");
        }
            //4.找出最多得票数（最大值）
        int max = arr[1];
        for (int i = 2; i < arr.length; i++) {
            if (max < arr[i]) {
                max = arr[i];
            }
        }
            //5.找出票最多的候选人
            //有可能发生一个情况，多个候选人票数相同
        for (int i = 1; i < arr.length; i++) {
            if (max == arr[i]) {
                System.out.println("第" + i + "号候选人最多得票数是：" + max);
            }
        }
        //6.统计弃票数和弃票率
        //arr[0]
        System.out.println("弃票数是：" + arr[0] + "，弃票率是：" + arr[0]*1.0/1000*100 + "%");

    }
}
