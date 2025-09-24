package javaPractice;

public class reveseString {
    public static void main(String[] args) {
        String s="Sailesh";
        String revStr="";
        for(int i=0;i<s.length();i++){
            revStr=s.charAt(i)+revStr;
        }
        System.out.println("After reverse Sailesh will be " + revStr);
    }
}
