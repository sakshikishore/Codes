class Solution {
    public long findPermutationDifference(String s, String t) {
        long ans=0;
        HashMap<Character, ArrayList<Integer>> h1 = new HashMap<Character, ArrayList<Integer>>();
        HashMap<Character, ArrayList<Integer>> h2 = new HashMap<Character, ArrayList<Integer>>();
        for (int i = 0; i < s.length(); i++) {
            if (!h1.containsKey(s.charAt(i))) {
                ArrayList<Integer> l = new ArrayList<Integer>();
                l.add(i);
                h1.put(s.charAt(i), l);
            } else {
                ArrayList<Integer> l = h1.get(s.charAt(i));
                l.add(i);
                h1.put(s.charAt(i), l);
            }
            if (!h2.containsKey(t.charAt(i))) {
                ArrayList<Integer> l = new ArrayList<Integer>();
                l.add(i);
                h2.put(t.charAt(i), l);
            } else {
                ArrayList<Integer> l = h2.get(t.charAt(i));
                l.add(i);
                h2.put(t.charAt(i), l);
            }
        }
        for(Map.Entry<Character,ArrayList<Integer>> entry:h1.entrySet())
        {
            char c=entry.getKey();
            ArrayList<Integer> l1=h1.get(c);
            ArrayList<Integer> l2=h2.get(c);
            for(int j=0;j<l1.size();j++)
            {
                ans+=Math.abs(l1.get(j)-l2.get(j));
            }
        }

        return ans;
    }
}
