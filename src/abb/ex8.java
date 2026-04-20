package abb;

import java.util.Scanner;

public class ex8 {
    public static void main(String[]args){
        System.out.println("请输入身高（米）和体重（kg）:");
        //bmi=体重/身高的平方
        double height=new Scanner(System.in).nextDouble();
        double weight=new Scanner(System.in).nextDouble();
        double bmi=weight/(height*height);
        if(height<=0||weight<=0) {System.out.println("输入错误");return;}
        if(bmi<18.5) System.out.println("身体状态：消瘦||健康风险：部分增加");
        else if(bmi>=18.5&&bmi<=23.9) System.out.println("身体状态：正常||健康风险：正常");
        else if(bmi>=24.0&&bmi<=26.9) System.out.println("身体状态：偏胖||健康风险：增加");
        else if(bmi>=27.0&&bmi<=29.9) System.out.println("身体状态：肥胖||健康风险：中度增加");
        else if(bmi>=30) System.out.println("身体状态：严重肥胖||健康风险：严重增加");
        else System.out.println("输入错误");


    }
}
