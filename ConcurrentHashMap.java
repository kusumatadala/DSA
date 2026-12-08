

import java.util.concurrent.*;


public class ConcurrentHashMap {
    public static void main (String[] args) throws Exception{
        java.util.concurrent.ConcurrentHashMap<String,Integer> counts=new java.util.concurrent.ConcurrentHashMap<>();
        ExecutorService pool= Executors.newFixedThreadPool(4);
        String[] words={
            "A","B","S","S","S","A","B","J","s","s"
        };
       for(String s:words){
        pool.submit(()->(counts.get(s)==null?counts.put(s,1):counts.put(s,counts.get(s)+1)));
       }
       pool.shutdown();
       pool.awaitTermination(5, TimeUnit.SECONDS);
       System.out.println(counts);
    }
    
}