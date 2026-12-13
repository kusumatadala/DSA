public class Substrings{
    public static int count(String s){
        int n=s.length();
        int ans=0,pl=0;
        int l=0,cl=1;
        while(l<n-1){
            if(s.charAt(l)==s.charAt(l+1)){
                cl++;
            }else{
                ans+=(Math.min(pl,cl));
                pl=cl;
                cl=1;
            }
            l++;
        }
        ans+=(Math.min(pl,cl));
        return ans;
    }
    public static void main(String[] args){
        System.out.println(count("00110"));
    }
}