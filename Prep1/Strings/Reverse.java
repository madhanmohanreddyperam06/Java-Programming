// Reverse a String

public class Reverse{
    public static void main(String[] args){
        String s = "programming";
        String rev = "";
        for(int i=s.length()-1;i>=0;i--){
            rev = rev + s.charAt(i);
        }
        System.err.println("The Reversed String is : " + rev);
    }
}