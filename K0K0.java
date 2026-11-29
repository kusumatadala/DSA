public class KOKO{
    //assuming 0 is not a valid pile size
    public static int koko(int[] a,int hrs){
        int s=a.length;
        int ans=-1;
        if(s>hrs)
            return -1;
        int l=1,h=0;
        for(int i=0;i<s;i++){
            h=Math.max(a[i],h);
        }
        while(h>=l){
            int mid=l+(h-l)/2;
            if(findhrs(a,mid)<=hrs){
                h=mid-1;
                ans=mid;
            }else{
                l=mid+1;
            }

        }
        return ans;
    }
    public static int findhrs(int[] a,int k){
        int hrs=0;
        for(int i=0;i<a.length;i++){
            int temp= a[i]%k;
            int cur= a[i]/k;
            if(temp!=0)
                cur++;
            hrs+=cur;
        }
        return hrs;
    }
}