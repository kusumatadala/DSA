public  class LongestContiguousRepetetion{
    public static int find(String s,int k){
        int n=s.length();
        int l=0,r=0,fm=0;
        int ans=0;
        int[] f=new int[26];
        while(r<n){
            char c=s.charAt(r);
            f[c-'A']+=1;
            fm=findMax(f);
            int sz=r-l+1;
            if(sz-fm<= k)
            {
                ans=Math.max(ans,sz);
            }else{
                char lc=s.charAt(l);
                f[lc-'A']-=1;
                l++;
            }
            r++;
        }
    return ans;
    }
    public static int findMax(int[] a){
        int ans=0;
        for(int i:a)
            ans=Math.max(ans,i);
        return  ans;
    }
    
    public static void main(String[] args) {
        System.out.println(find("AABABABA",1));
    }
}