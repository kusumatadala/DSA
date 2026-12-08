
import java.util.ArrayDeque;

public class DailyTemperatures{
    public static int[] find(int a[]){
        int l= a.length;
        ArrayDeque<Integer> st= new ArrayDeque<>();
        int[] ans=new int[l];
        int i=0;
        while(i<l){
            while(!st.isEmpty() && a[i]>a[st.peek()]){
                int j=st.pop();
                ans[j]=i-j;
            }
            st.push(i);
            i++;
        }
        for(int j:ans){
            System.out.println(j);
        }
        return  ans;

    }
    public static void main(String[] args) {
        int[] a= {73, 74, 75, 71, 69, 72, 76, 73};
        find(a);
    }

}