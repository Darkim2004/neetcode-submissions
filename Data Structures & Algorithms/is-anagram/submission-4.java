public class Solution {
    public boolean isAnagram(String s, String t) {
        char[] a = s.toCharArray();
        char[] b = t.toCharArray();
        Map <Character, Integer> map = new HashMap();
        for(char c : a){
            if(map.containsKey(c)){
                map.put(c, map.get(c) - 1);
            }
            else{
                map.put(c, -1);
            }
        }
        for(char c : b){
            if(map.containsKey(c)){
                map.put(c, map.get(c) + 1);
            }
            else{
                map.put(c, 1);
            }
        }
        for (int i : map.values()){
            if (i != 0){
                return false;
            }
        }
        return true;
    }
}
