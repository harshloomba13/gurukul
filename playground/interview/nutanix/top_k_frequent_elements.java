/*
Top K Frequent Elements

Problem: Given an integer array nums and an integer k, return the k most frequent
elements. You may return the answer in any order.

Example:
Input:  nums = [1,1,1,2,2,3], k = 2
Output: [1,2]
*/

public class TopKFrequentElements {
    public static void main(String[] args) {
        // TODO: implement topKFrequent
        Map<Integer, Integer> frequencyMap = new HashMap<>();
        for(int num : nums) {
            frequencyMap.put(num, frequencyMap.getOrDefault(num, 0) + 1);
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> frequencyMap.get(a) - frequencyMap.get(b));
        for(int num : frequencyMap.keySet()) {
            if(pq.size() < k) {
                pq.offer(num);
            } else {
                if(frequencyMap.get(num) > frequencyMap.get(pq.peek())) {
                    pq.poll();
                    pq.offer(num);
                }
            }
        }
        int[] result = new int[k];
        for(int i = 0; i < k; i++) {
            result[i] = pq.poll();
        }
        return result;
    }
}
