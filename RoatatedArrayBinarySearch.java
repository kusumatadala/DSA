public class Solution{
    public int search(int[] a,int t){
        int l=0;
        int h=a.length-1;
        while(h>=l){
            int mid=l+(h-l)/2;
            if(a[mid]==t)
                return mid;
            if(a[l]==a[mid] && a[mid]==a[h]){
                l++;
                h--;
                continue;
            }
            if(a[l]<= a[mid]){
                if(a[mid]>t && a[l]<=t)
                {
                    h=mid-1;
                }
                else
                    l=mid+1;
            }
            else{
                if(a[mid]<t && a[h]>=t){
                    l=mid+1;
                }
                else
                    h=mid-1;
            }
        }
        return -1;
    }

}