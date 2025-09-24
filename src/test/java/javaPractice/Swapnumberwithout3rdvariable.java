package javaPractice;

public class Swapnumberwithout3rdvariable {
    public static void main(String[] args) {
        int a=10;
        int b=20;

        a=a+b;
        b=a-b;
        a=a-b;

        System.out.println("After Swap value of a= "+a);
        System.out.println("After Swap value of b= "+b);
    }
}
