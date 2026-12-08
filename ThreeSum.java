
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ThreeSum{
    public static List<List<Integer>> threeSum(int[] a,int t){
        List<List<Integer>> ans=new ArrayList<>();
        Arrays.sort(a);
        for(int i=0;i<a.length;i++){

        if(i!=0 && a[i]==a[i-1])
                continue;
            int j=i+1;
            int k=a.length-1;
            int req=t-a[i];
            while(j<k){
                int s=a[j]+a[k];
                if(s>req){
                    k--;
                    while(j<k && a[k]==a[k+1]){
                    k--;
                }
                }
                else if(s<req){
                    j++;
                    while(j<k && a[j]==a[j-1])
                    j++;
                }else{
                    ans.add(new ArrayList<>(List.of(a[i],a[j],a[k])));
                    System.out.println(a[i]+" "+a[j]+" "+a[k]);
                    j++;
                    while(j<k && a[j]==a[j-1])
                    j++;
                    k--;
                    while(j<k && a[k]==a[k+1]){
                    k--;
                }
                }
                
                
            }
          
        }
    return  ans;
    }
    public static void main(String[] args) {
        int[] a={-4,1,-1,-1,0,-2};
        threeSum(a,0);
    }
}