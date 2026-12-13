
import java.util.Arrays;



public class AsteroidCollision{
    public static int[] solve(int[] a){
        int[] st=new int[a.length];
        int i=0;
        int top=-1;
        while(i<a.length){
            if(top==-1 || st[top]<0 || a[i]>0){
                top++;
                st[top]=a[i];
                i++;
                continue;
            }
            while(top>=0 && st[top]>0 && a[i]<0){
                    int survivor=st[top]+a[i];
                    if(survivor==0){
                        top--;
                        i++;
                        break;
                    }
                    else if (survivor>0){
                        i++;
                        break;
                    }else{
                        top--;
                    }
             
            }
        }
        return  Arrays.copyOfRange(st, 0, top+1);
    }
    public static void main(String[] args) {
        int[] a={5,10,-5};
        System.out.println(Arrays.toString(solve(a)));
    }
}