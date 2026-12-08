class Solution {
    public String decryptMessage(String s) {
        StringBuilder result = new StringBuilder("");
        String str[] = s.split(" ");
        for (int j = 0; j < str.length; j++) {
            String p[] = str[j].split("#");
            int x = Integer.parseInt(p[1]);
            x = x % 26;
            StringBuilder q = new StringBuilder("");
            for (int k = 0; k < p[0].length(); k++) {
                int y = p[0].charAt(k) - 'a';
                y = ((y - x) + 26) % 26;
                q.append((char) (97 + y));
            }
            if (j == 0) {
                result.append(q);
            } else {
                result.append(" ");
                result.append(q);
            }
        }

        return result.toString();
    }
}
