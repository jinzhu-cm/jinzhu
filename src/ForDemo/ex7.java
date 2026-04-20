package ForDemo;

public class ex7 {
    public static void main(String[] args) {
        //打印棱形
        /*
           *
          ***
         *****
        *******
         *****
          ***
           *
        */
        for(int i=1;i<=4;i++){
            for(int j=i;j<=3;j++) {
                System.out.print(" ");
            }
            for (int j=1; j <= 2*i-1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
        //下半部分
        for(int i=3;i>=1;i--) {
            for (int j =i; j <= 3; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
