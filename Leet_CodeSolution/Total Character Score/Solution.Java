class Solution {
    public int calculateScore(String word, String chars, int[] limits) {
        int ans = 0;
        int ch[] = new int[26];
        for (int i = 0; i < word.length(); i++) {
            ch[word.charAt(i) - 'a']++;
        }

        for (int i = 0; i < limits.length; i++) {
            int c = chars.charAt(i) - 'a';
            ans += Math.min(limits[i], ch[c]);
        }
        return ans;
    }
}
