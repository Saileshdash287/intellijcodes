package javaPractice;

public class SwapnumberUsing3rdVariable {
    public static void main(String[] args) {
        int a=10;
        int b=20;
        int c;

        c=a+b; //30
        a=c-a; //30-20=10
        b=c-a; //30-10=20

        System.out.println("After swap value of a=" + a);
        System.out.println("After swap value of  b=" + b);
    }
}
