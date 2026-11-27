import java.util.Math;

public solution{
    public int[] findlongestsubarray(int[] a){
        int st=0;
        int[] bst=new int[2];
        int s=a[0];
        bst[0]=0;
        bst[1]=0;
        int ms=s;
        for(int i=1;i<a.length;i++){
            if(a[i]>s+a[i]){
                st=i;
                s=a[i];
            }
            else{
                s+=a[i];
            }
            if(s>ms){
                bst[0]=st;
                bst[1]=i;
                ms=s;
            }
        }
    system.out.println( bst[0]+" ,"+bst[1]);
    return bst;
    }
    
    public static void main(String[] args){
        int a[]=new int[]{5, 4, -20, 2, 3};
        int b[]=new int[]{-5, -2, -8};
        int c[]=new int[]{-2, 1, -3, 4, -1, 2, 1, -5, 4};
        findlongestsubarray(a);
        findlongestsubarray(b);
        findlongestsubarray(c);
        
    }
}