
import java.util.HashMap;
import java.util.Map;

public class StrictlyDifferentNeighbours{
    public static String rearrange(String s){
        int n=s.length();
        if(n==0)
            return "";
        char[] ans=new char[n];
        HashMap<Character,Integer> f=new HashMap<>(26);
        int fm=1;
        char cm=s.charAt(0);
        for(char c:s.toCharArray()){
            f.merge(c,1,Integer::sum);
            int count=f.get(c);
            if(count>fm){
                fm=count;
                cm=c;
            }
        }
        int i=0;
        if(fm> (n+1)/2)
            return "";
        for(int j=0;j<fm;j++){
                ans[i]=cm;
                i+=2;
                if(i>=n)
                    i=1;
            }
            f.remove(cm);
        for(Map.Entry<Character,Integer> e:f.entrySet()){
            Integer v=e.getValue();
            Character k=e.getKey();
            for(int j=0;j<v;j++){
                ans[i]=k;
                i+=2;
                if(i>=n)
                    i=1;
            }
        }
        return new String(ans);


        

    }
    
}