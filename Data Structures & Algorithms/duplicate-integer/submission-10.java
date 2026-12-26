public class Solution {
    public boolean hasDuplicate(int[] nums) {
        Map<Integer, Integer> map = new HashMap();
        for (int n : nums){
            if ((map.put(n, 0))!=null){
                return true;
            }
        }
        return false;
    }
}