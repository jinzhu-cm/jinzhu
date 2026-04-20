package ForDemo;

public class ex8 {
    public static void main(String[] args) {
        //打印空心棱形
        /*
          *
         * *
        *   *
         * *
          *
         */
        for (int i = 1; i <= 3; i++) {
            for (int j = i; j <=2; j++) {
                System.out.print(" ");
            }//打印第一个*号
            System.out.print("*");
            //打印中间空格和第二个星号（第一行除外
            if(i>1){
                for (int j = 1; j <=2*i-3; j++) {
                    System.out.print(" ");
                }
                System.out.print("*");
            }
            System.out.println();
        }
        for (int i =2; i >=1; i--) {
            for (int j = i; j <=2; j++) {
                System.out.print(" ");
            }
            //打印第一个*号
            System.out.print("*");
            //打印中间空格和第二个星号（第一行除外)
            if(i>1){
                for (int j = 1; j <=2*i-3; j++) {
                    System.out.print(" ");
                }
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
