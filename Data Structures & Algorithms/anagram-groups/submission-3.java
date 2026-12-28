class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<Map<Character, Integer>, List<String>> map1 = new HashMap<>();
        for(String s : strs){
            if (map1.containsKey(createAnagramMap(s))) {
                map1.get(createAnagramMap(s)).add(s);
            }
            else{
                List<String> l = new ArrayList<>();
                l.add(s);
                map1.put(createAnagramMap(s), l);
            }
        }

        List<List<String>> l2 = new ArrayList<>(map1.values());

        return l2;
    }

    private Map<Character, Integer> createAnagramMap(String s) {
        char[] characters = s.toCharArray();
        Map<Character, Integer> map2 = new HashMap<>();
        for(char c : characters){
            if (map2.containsKey(c)) {
                map2.put(c, map2.get(c)+1);
            }
            else{
                map2.put(c, 0);
            }
        }
        return map2;
    }
}
