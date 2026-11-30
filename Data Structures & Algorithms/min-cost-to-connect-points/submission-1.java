class Solution {

    private class Node {
        int node, cost;
        public Node(int n, int c){
            this.node = n;
            this.cost = c;
        }
    }

    public int minCostConnectPoints(int[][] points) {
        int n = points.length;
        List<List<Node>> graph = new ArrayList<>();
        for(int i=0; i<n; i++){
            graph.add(new ArrayList<>());
        }
        for(int i=0; i<n; i++){
            for(int j=i+1; j<n; j++){
                int cost = getDistance(points[i], points[j]);
                graph.get(i).add(new Node(j, cost));
                graph.get(j).add(new Node(i, cost));
            }
        }

        int totalCost = 0, visited = 1;
        boolean[] vis = new boolean[n];
        vis[0] = true;
        Queue<Node> pq = new PriorityQueue<>((n1, n2) -> (n1.cost-n2.cost));
        for(Node node: graph.get(0)){
            pq.offer(node);
        }

        while(!pq.isEmpty() && visited<n){
            Node node = pq.poll();
            int p = node.node;
            int c = node.cost;

            if(vis[p])
                continue;
            vis[p]=true;
            visited++;
            totalCost += c;
            System.out.println("v:"+p+" c:"+c+" cost:"+totalCost);
            for(Node adj: graph.get(p)){
                pq.offer(adj);
            }
        }

        return visited==n ? totalCost : -1;
    }

    private int getDistance(int[] p1, int[] p2){
        return (Math.abs(p1[0]-p2[0]) + Math.abs(p1[1]-p2[1]));
    }
}
