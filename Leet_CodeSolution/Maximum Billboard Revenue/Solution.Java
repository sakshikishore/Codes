class Solution {
    public long maxRevenue(int[] positions, int[] revenue, int gap, int boost) {
        long arr[][] = new long[positions.length][3]; // arr[i][0]=making billboard, arr[i][1]=making digital bill board, arr[i][2]=not including any billiboard
        for (int i = 0; i < positions.length; i++) {
            if (i == 0) {
                arr[i][0] = revenue[i]*1l;
                arr[i][1] = boost * (revenue[i]*1l);
                arr[i][2] = revenue[i]*1l;
            } else {
                int low = 0, high = i;
                int diff = positions[i] - gap;
                while (low <= high) {
                    int mid = (low + high) / 2;
                    if (positions[mid] < diff) {
                        low = mid + 1;
                    } else if (positions[mid] > diff) {
                        high = mid - 1;
                    } else {
                        low = mid;
                        break;
                    }
                }
                if(positions[low]>diff)
                {
                    low=low-1;
                }
                if (low<0 || (low == i || positions[low]>diff)) {
                      arr[i][0] = revenue[i]*1l;
                arr[i][1] = boost * (revenue[i]*1l);
                arr[i][2] = revenue[i]*1l;
                } else {
                    long p = Math.max(arr[low][0], arr[low][2]);
                    arr[i][0] = revenue[i] + p;

                    arr[i][2] = arr[low][2] + revenue[i];
                    diff = positions[i] - (2 * gap);
                    System.out.println(diff);
                    if (diff > 0) {
                        low = 0;
                        high = i;
                        while (low <= high) {
                            int mid = (low + high) / 2;
                            if (positions[mid] < diff) {
                                low = mid + 1;
                            } else if (positions[mid] > diff) {
                                high = mid - 1;
                            } else {
                                low = mid;
                                break;
                            }
                        }
                        if(positions[low]>diff)
                        {
                            low=low-1;
                        }
                        if (low<0 || (low == i || positions[low]>diff)) {
                            arr[i][1] = boost * revenue[i]*1l;
                        } else {
                            arr[i][1] = (boost * (revenue[i]*1l)) + arr[low][2];
                            arr[i][0] = Math.max(revenue[i] + arr[low][1], arr[i][0]);
                        }
                    } else {
                        arr[i][1] = boost * (revenue[i]*1l);
                    }
                }
                if (arr[i - 1][0] > arr[i][0]) {
                    arr[i][0] = arr[i - 1][0];
                }
                if (arr[i - 1][1] > arr[i][1]) {
                    arr[i][1] = arr[i - 1][1];
                }
                if (arr[i - 1][2] > arr[i][2]) {
                    arr[i][2] = arr[i - 1][2];
                }
            }
        }

        long max = Math.max(arr[arr.length - 1][0], arr[arr.length - 1][1]);
        max = Math.max(arr[arr.length - 1][2], max);
        return max;
    }
}
