class Solution {
    public int lastStoneWeight(int[] stones) {
        PriorityQueue<Integer> pq =
            new PriorityQueue<>(Collections.reverseOrder());

        for (int stone : stones) {
            pq.add(stone);
        }

        while (pq.size() > 1) {
            int maxOne = pq.poll();
            int maxTwo = pq.poll();

            if (maxOne != maxTwo) {
                pq.add(maxOne - maxTwo);
            }
        }

        return pq.isEmpty() ? 0 : pq.peek();
    }
}