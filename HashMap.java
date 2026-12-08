public  class HashMap{
    public static int spread(int k){
        return k ^ (k>>>16);
    }
    public static void main(String[] args){
        int n=16;
        String[] keys={"kusuma","venkatesh","guddu"};
        for(String k:keys){
            int h=k.hashCode();
            h=spread(h) & (n-1);
            System.out.println(k+":"+h);
        }
    }
}