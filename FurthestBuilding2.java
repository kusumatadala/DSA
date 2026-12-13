
import java.util.PriorityQueue;

public class FurthestBuilding2{
    public static int findFurthestBuilding(int[] h,int b,int l){
        int ans=-1;
        int prev=h[0];
        PriorityQueue<Integer> hp= new PriorityQueue<>();
        for(int i:h){
           int c=i-prev;
           if(c>0){
                hp.add(c);
            if(l>0){
                l--;
            }
            else {
                int j=hp.poll();
                b-=j;
                if(b<0)
                    return ans;

            }
           }
           ans++;
           prev=i;
            
            
        }
        return ans;
    }

    public static void main(String[] args) {
        int[] h={1, 4, 6, 12};
        System.err.println(findFurthestBuilding(h, 5, 1));
    }
}