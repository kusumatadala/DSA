
import java.util.Collections;
import java.util.PriorityQueue;

public class FurthestBuilding{
    public static int findFurthestBuilding(int[] h,int b,int l){
        int ans=-1;
        int prev=h[0];
        PriorityQueue<Integer> hp= new PriorityQueue<>(Collections.reverseOrder());
        for(int i:h){
            if(prev<i)
            {
            int c=i-prev;
            if(b<c ){
                if(l<=0)
                return ans;
                else if(hp.size()>0 && c<=hp.peek()){
                        int j=hp.poll();
                        hp.add(c);
                        b+=(j-c);
                }
                
                    l--;
            }
            else{
                hp.add(c);
                b-=c;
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