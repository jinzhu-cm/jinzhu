package abb;

public class ex10 {
    public static void main(String[] args) {
        //利用switch模拟计算器+-*/
        int a=10;
        int b=20;
        String atm="*";
        int amm=switch(atm){
            case "+" -> a+b;
            case "-" -> a-b;
            case "*" -> a*b;
            case "/" -> a/b;
            default -> 0;
        };
        System.out.println(amm);
    }
}
