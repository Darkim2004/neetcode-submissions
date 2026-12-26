public class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> map = new HashSet();
        for (int n : nums){
            if ((map.add(n))==false){
                return true;
            }
        }
        return false;
    }
}