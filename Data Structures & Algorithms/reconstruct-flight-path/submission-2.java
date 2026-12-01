class Solution {

    public List<String> findItinerary(List<List<String>> tickets) {
        Map<String, PriorityQueue<String>> graph = new HashMap<>();
        for(List<String> ticket: tickets){
            graph.computeIfAbsent(ticket.get(0), k -> new PriorityQueue<>())
                .add(ticket.get(1));
        }
        LinkedList<String> itinery = new LinkedList<>();
        Stack<String> stk = new Stack<>();
        stk.push("JFK");

        while(!stk.isEmpty()){
            String curr = stk.peek();
            if(!graph.containsKey(curr) || graph.get(curr).isEmpty()){
                itinery.addFirst(stk.pop());
            } else {
                stk.push(graph.get(curr).poll());
            }
        }

        return itinery;
    }
}
