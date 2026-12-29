class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map <Integer, Integer> map = new HashMap();
        for (int n : nums){
            if (map.containsKey(n)) {
                map.put(n, map.get(n)+1);
            }
            else{
                map.put(n, 0);
            }
        }
        List <Integer> l = new ArrayList<>(map.keySet());
        l.sort(Comparator.comparingInt(key -> (map.get(key) * (-1))));
        return l.subList(0, k).stream().mapToInt(i -> i).toArray();
    }
}
