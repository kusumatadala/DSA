public class BinarySearch{
    public  int search(int[] a,int t){
        int l=0;
        int h=a.length-1;
        int lo=-1;
        while(h>=l){
        int mid=l+(h-l)/2;
            if(a[mid]==t){
                lo=mid;
                l=mid+1;
            }
            else if(a[mid]>t){
                h=mid-1;
            }
            else{
                l=mid+1;
            }
        }
        if(lo==-1)
            return 0;
        l=0,h=a.length-1;
        int fo=-1;
        while(h>=l){
        int mid=l+(h-l)/2;
            if(a[mid]==t){
                fo=mid;
                h=mid-1;
            }
            else if(a[mid]>t){
                h=mid-1;
            }
            else{
                l=mid+1;
            }
        }
        return lo-fo+1;
    }
}