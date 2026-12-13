
import java.util.ArrayDeque;
import java.util.Deque;

public class MaxSlidingWindow{
    public static int[] findMax(int[] a,int k){
        int n=a.length;
        Deque<Integer> q=new ArrayDeque<>();
        int[] ans=new int[n];
        int p=0;
        for(int i=0;i<k;i++){
            while(!q.isEmpty() && a[q.peekLast()]>=a[i]){
                q.pollLast();
            }
            q.add(i);
        }
        int i=0;
        for( int j=k;j<n;j++){
            ans[p]=a[q.peekFirst()];
            System.out.println(ans[p]);
            p++;
            i++;
            if(q.peekFirst()<i){
                q.pollFirst();
            }
            while(!q.isEmpty() && a[q.peekLast()]>=a[j]){
                q.pollLast();
            }
            q.add(j);

        }
        ans[p]=a[q.peekFirst()];
        System.out.println(ans[p]);
        return ans;
    }
    public static void main(String[] args) {
        int[] a={1,3,-1,-3,5,3,6,7};
        int k=3;
        findMax(a, k);
    }
}