import java.util.HashMap;
public class LongestSubstringWithOutRepetetion{
    public static int longest(String s){
        HashMap<Character,Integer> mp=new HashMap<>();
        int st=0,l=0;
        for(int i=0;i<s.length();i++){
            Character c=s.charAt(i);
            Integer ls=mp.get(c);
        if(ls!=null && st<=ls){
            st=ls+1;
        }
        mp.put(c,i);
        l=Math.max(l,i-st+1);
        }
        return l;
    }
    public static void main(String[] args) {
        int a=longest("abcabcab");
        int b=longest("abba");
        int c=longest("");
        System.out.println(a+" "+b+" "+c);
    }
}