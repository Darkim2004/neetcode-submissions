public class Solution {

    public String encode(List<String> strs) {
        StringBuilder builder = new StringBuilder();
        for (String s : strs) {
            builder.append(s);
            builder.append("%n");
        }
        return builder.toString();
    }

    public List<String> decode(String str) {
        List<String> strs = new ArrayList<>();
        char[] characters = str.toCharArray();
        int j = 0;
        for (int i = 0; i < str.length()-1; i++) {
            if (characters[i] == '%' && characters[i+1]=='n') {
                String s = new String(Arrays.copyOfRange(characters, j, i));
                strs.add(s);
                j = i + 2;
                i+=1;
            }
        }
        return strs;
    }
}