package ForDemo;

public class ex4 {
    public static void main(String[] args) {
        //求1-100的偶数和
        int sum=0;
        for(int i=0;i<=100;i+=2){
            sum+=i;
        }
        System.out.println("1-100的偶数和为："+sum);
    }
}
