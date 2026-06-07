package Strings;

public class Stringcompression {
    public static void main(String[] args) {
        String str="aaabbc";
        int count=0;
        while(count<str.length()){
            char ch=str.charAt(count);
            for (int i = 0; i <str.length(); i++) {
                if(ch==str.charAt(i)){
                    count++;
                }
                else{
             }
                break;
            }
        }
    }
}
