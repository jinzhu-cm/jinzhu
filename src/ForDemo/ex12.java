package ForDemo;

import java.util.Random;

public class ex12 {
    public static void main(String[] args) {
        //已知数组元素：1,2,3,4,5，6,7,8,9,10
        //需求：将数组元素打乱并进行遍历，并打印

        //定义数组
        int[] arr = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
        Random r =new Random();
        for (int i = 0; i < arr.length; i++) {
            int num=r.nextInt(arr.length);
            //交换元素
            int temp = arr[i];
            arr[i] = arr[num];
            arr[num] = temp;
        }
        //遍历数组，输出结果
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
