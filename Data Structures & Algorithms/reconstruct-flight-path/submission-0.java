class Solution {
    public List<String> findItinerary(List<List<String>> tickets) {
        //have to code it with hierholzer algorithm
        //dfs soln may work but thats a brute force method and it will most definitely TLE...
        HashMap<String, PriorityQueue<String>> priorityMap = new HashMap<>();
        List<String> result = new ArrayList<>();

        for(List<String> pair: tickets){
            String from = pair.get(0);
            String to = pair.get(1);
            priorityMap.computeIfAbsent(from, k -> new PriorityQueue<>()).offer(to);
        }

        Stack<String> personalStack = new Stack<>();
        personalStack.push("JFK");

        while(!personalStack.isEmpty()){
            String popped = personalStack.peek();
            PriorityQueue<String> temp = priorityMap.get(popped);
            if (temp != null && !temp.isEmpty()) {
                    personalStack.push(temp.poll());
            }
            else {
                    result.addFirst(personalStack.pop());
            }
        }

        //Collections.reverse(result);
        return result;
    }
}