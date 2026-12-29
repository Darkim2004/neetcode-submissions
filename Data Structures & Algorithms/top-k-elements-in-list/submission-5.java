class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap();
        for (int n : nums) {
            if (map.containsKey(n)) {
                map.put(n, map.get(n) + 1);
            } else {
                map.put(n, 1);
            }

        }
        @SuppressWarnings("unchecked")
        List<Integer>[] bucket = new List[nums.length + 1];
        for (int n : map.keySet()) {

            int frequency = map.get(n);

            if (bucket[frequency] == null) {
                bucket[frequency] = new ArrayList<>();
            }
            bucket[frequency].add(n);

        }
        int[] resoult = new int[k];
        int resoults = 0;
        for (int i = nums.length; i > 0 && resoults < k; i--) {
            if (bucket[i]!=null) {
                for (int j : bucket[i]) {
                    resoult[resoults] = j;
                    resoults++;
                }

            }
        }
        return resoult;
    }
}
