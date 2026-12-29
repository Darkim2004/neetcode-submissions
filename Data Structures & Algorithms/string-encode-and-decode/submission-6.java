class Solution {

    public String encode(List<String> strs) {
        StringBuilder str = new StringBuilder();
        for (String s : strs) {
            str.append(s + "%n");
        }
        return str.toString();
    }

    public List<String> decode(String str) {
        char[] chars = str.toCharArray();
        List<String> strs = new ArrayList<>();

        int j = 0;
        for (int i = 0; i < chars.length - 1; i++) {
            if (chars[i] == '%' && chars[i + 1] == 'n') {
                String a = new String(Arrays.copyOfRange(chars, j, i));
                strs.add(a);
                if (i+2 >= chars.length ) {
                    return strs;
                }
                j = i+2;
                i++;
            }
        }
        return strs;
    }
}
