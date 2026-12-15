class Solution {
    public long countPairs(int[] nums, int d) {
        long ans = 0;
        HashMap<Integer, ArrayList<Integer>> h = new HashMap<Integer, ArrayList<Integer>>();
        for (int i = 0; i < nums.length; i++) {
            int x = nums[i];
            int sum = 0;
            while (x > 0) {
                int r = (x % 10);
                sum += r;
                x = x / 10;
            }
            if (!h.containsKey(sum)) {
                ArrayList<Integer> l = new ArrayList<Integer>();
                l.add(i);
                h.put(sum, l);
            } else {
                ArrayList<Integer> l = h.get(sum);
                l.add(i);
                h.put(sum, l);
            }
        }

        for (int i = 0; i < nums.length; i++) {
            int x = nums[i];
            int sum = 0;
            while (x > 0) {
                int r = (x % 10);
                sum += r;
                x = x / 10;
            }
            ArrayList<Integer> l = h.get(sum);
            int low = 0, high = l.size() - 1, index = 0;
            while (low <= high) {
                int mid = (low + high) / 2;
                if (l.get(mid) == i) {
                    index = mid;
                    break;
                } else if (l.get(mid) > i) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }
            int t = i + d;
            low = index + 1;
            high = l.size() - 1;
            while (low <= high) {
                int mid = (low + high) / 2;
                if (l.get(mid) == t) {
                    low = mid;
                    break;
                } else if (l.get(mid) > t) {
                    high = mid - 1;
                } else {
                    low = mid + 1;
                }
            }

            ans += l.size() - low;

        }

        return ans;
    }
}
