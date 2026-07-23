class Solution {
    public List<String> maxNumOfSubstrings(String s) {
        //intialise the graph
        List<Integer>[] graph=new ArrayList[26];
        for(int i=0;i<26;i++){
            graph[i]=new ArrayList();
        }
        int prev=-1;
        //build the adjacency list
        for(char c:s.toCharArray()){
            int ind=c-'a';
            if(prev>=0){
                graph[prev].add(ind);
            }
            prev=ind;
        }
        List<Integer> stack=new ArrayList();
        boolean[] visited=new boolean[26];
        int root=s.toCharArray()[0]-'a';
        //do dfs
        dfs(graph,stack,visited,root);
        //transpose
        List<Integer>[] grapht=new ArrayList[26];
        for(int i=0;i<26;i++){
            grapht[i]=new ArrayList();
            visited[i]=false;
        }
        for(int i=0;i<26;i++){
            for(Integer node: graph[i]){
                grapht[node].add(i);
            }
        }
        //do dfs
        List<String> ans=new ArrayList();
        while(!stack.isEmpty()){
            int node=stack.remove(stack.size()-1);
            if(visited[node])
                continue;
            List<Integer> temp=new ArrayList();
            dfs(grapht,temp,visited,node);
            String tempString="";
            for(Integer i:temp){
                tempString+=(char) (i+'a');
            }
            ans.add(tempString);
        }
        return ans;
        
    }
    public void dfs(List<Integer>[] graph,List<Integer> stack,boolean[] visited,int root){
        if(!visited[root]){
            visited[root]=true;
            for(Integer node:graph[root]){
                dfs(graph,stack,visited,node);
            }
            stack.add(root); 
        }
    }
}
