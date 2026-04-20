package ForDemo;

public class ex13 {
    //给定两个长方形，判断哪个长方形面积大
    //如何定义方法
    public static void main(String[] args) {
        double len1=9.3;
        double len2=9.6;
        double wid1=5.3;
        double wid2=54.5;
        double area1=getArea(len1,wid1);
        double area2=getArea(len2,wid2);
        if (area1>area2){
            System.out.println("长方形1面积大");
        }else if (area2>area1){
            System.out.println("长方形2面积大");
        }else{
            System.out.println("面积相同");
        }
    }
    public static double getArea(double len,double wid){
        return len*wid;
    }
}
