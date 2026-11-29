public class CapableShip{
    public static int findCapacity(int days,int[] w){
        int l=w[0];
        int h=0;
        int ans=h;
        for(int i:w){
            l=Math.max(i,l);
            h+=i;
        }
        while(h>=l){
            int mid=l+(h-l)/2;
            if(findDays(w,mid,days)<=days){
                ans=mid;
                h=mid-1;
            }else{
                l=mid+1;
            }

        }
        return ans;
    }
    public static int findDays(int[] w,int c,int days){
        int d=0;
        int s=0;
        for(int i:w){
            if(c-s<i)
                {
                    d+=1;
                    s=i;
                }
            else
                s+=i;
            if(d>days){
                return Integer.MAX_VALUE;
            }
        }
        d++;
        return d;
    }
    public static void main(String[] args){
        int[] weights = {1, 2, 3};
        int capacity = 6;
        int days = 1;
        System.out.println(findDays(weights,capacity,days));
       System.out.println(findCapacity(days,weights));
        
    }
}