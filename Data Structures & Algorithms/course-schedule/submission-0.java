class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> graph= new ArrayList<>();
        int[] inDegree= new int[numCourses];
        for(int i=0;i<numCourses;i++){
            graph.add(new ArrayList<>());
        }
        for(int[] pre: prerequisites){
            int a=pre[0];
            int b=pre[1];
            graph.get(b).add(a);
            inDegree[a]++;
        }
        Queue<Integer> q= new ArrayDeque<>();
        for(int i=0;i<numCourses;i++){
            if(inDegree[i]==0){
                q.offer(i);
            }
        }
        int count=0;
        while(!q.isEmpty()){
            int cur=q.poll();
            count++;
            for(int next: graph.get(cur)){
                inDegree[next]--;
                if(inDegree[next]==0){
                    q.offer(next);
                }
            }
        }
        return count==numCourses;
    }
}
