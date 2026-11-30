class Solution {
    private class Node {
        int v, d;
        public Node(int v, int d){
            this.v = v;
            this.d = d;
        }
    }

    private List<List<Node>> createGraph(int n, int[][] edges){
        List<List<Node>> graph = new ArrayList<>();
        
        for(int i=0; i<n; i++){
            graph.add(i, new ArrayList<>());
        }

        System.out.println("N: "+ n);
        for(int[] edge: edges){
            int u = edge[0]-1, v = edge[1]-1, d = edge[2];
            System.out.println("u: "+ edge[0]);
            graph.get(u).add(new Node(v, d));
        }

        return graph;
    }

    public int networkDelayTime(int[][] times, int n, int k) {
        List<List<Node>> graph = createGraph(n, times);
        int[] distance = new int[n];
        boolean[] vis = new boolean[n];
        Arrays.fill(distance, Integer.MAX_VALUE);
        distance[k-1] = 0;

        Queue<Node> pq = new PriorityQueue<>((n1, n2) -> (n1.d - n2.d));
        pq.offer(new Node(k-1, 0));

        while(!pq.isEmpty()) {
            Node node = pq.poll();
            int v = node.v;
            int w = node.d;

            if(vis[v])
                continue;
            vis[v] = true;

            if(w > distance[v])
                continue;

            for(Node u: graph.get(v)){
                distance[u.v] = Math.min(w+u.d, distance[u.v]);
                pq.offer(new Node(u.v, distance[u.v]));
            }
        }

        return getTime(distance);
    }

    private int getTime(int[] distance){
        int dist = Integer.MIN_VALUE;
        for(int d: distance){
            System.out.println("d: "+ d);
            if(d==Integer.MAX_VALUE)
                return -1;
            dist = Math.max(dist, d);
        }
        return dist;
    }
}
