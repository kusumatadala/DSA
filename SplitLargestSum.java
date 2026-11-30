public class SplitLargestSum{
    public static long split(int[] a,int k){
        long l=0L;
        long h=0L;
        for(int i:a){
            l=Math.max(l,i);
            h+=i;
        }
        long ans=h;
        while(h>=l){
            long mid=l+(h-l)/2;
            long Ls=find(a,mid,k);
            if(Ls!=-1){
                h=Ls-1;
                ans=Ls;
            }
            else
                l=mid+1;
        }
        return ans;
    }
    public static long find(int[] a,long s,int k){
        long c=0;
        long ans=0;
        for(int i:a){
            if(s-c<i){
                k--;
                ans=Math.max(ans,c);
                c=i;
            }
            else{
                c+=i;
            }
            if(k<0)
                return -1;
        }
        k--;
        ans=Math.max(ans,c);
        return k<0?-1:ans;

    }
    public static void main(String[] args){
         int[] nums = {1, 2, 3, 4, 5};
         int k = 2;
         System.out.println(split(nums,k));

    }
}