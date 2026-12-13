public class Solution {
    public String replaceDigits(String s){
        String result="";
        for (int i = 0; i < s.length(); i+=2){
            result += s.charAt(i);
            if (i<s.length()-1){
                result += ""+(char) (s.charAt(i) + s.charAt(i+1)-'0');
            }
        }
        return result;
    }
}