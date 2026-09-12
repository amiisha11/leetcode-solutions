class Solution {
    public int[] maximumWeight(List<List<Integer>> intervals) {
        int n = intervals.size();
        
        // Attach original index: [l, r, weight, originalIndex]
        int[][] arr = new int[n][4];
        for (int i = 0; i < n; i++) {
            List<Integer> iv = intervals.get(i);
            arr[i][0] = iv.get(0);
            arr[i][1] = iv.get(1);
            arr[i][2] = iv.get(2);
            arr[i][3] = i;
        }
        
        // Sort by right endpoint
        Arrays.sort(arr, (a, b) -> Integer.compare(a[1], b[1]));
        
        int[] rights = new int[n];
        for (int i = 0; i < n; i++) rights[i] = arr[i][1];
        
        // prev[i] = largest j < i with rights[j] < arr[i][0]
        int[] prev = new int[n];
        Arrays.fill(prev, -1);
        for (int i = 0; i < n; i++) {
            int l = arr[i][0];
            int lo = 0, hi = i - 1, res = -1;
            while (lo <= hi) {
                int mid = (lo + hi) >>> 1;
                if (rights[mid] < l) {
                    res = mid;
                    lo = mid + 1;
                } else {
                    hi = mid - 1;
                }
            }
            prev[i] = res;
        }
        
        final int K = 4;
        
        // dp[k][i] = max score using at most k intervals from first i+1 sorted intervals
        long[][] dp = new long[K + 1][n];
        for (int k = 1; k <= K; k++) {
            for (int i = 0; i < n; i++) {
                long skip = (i > 0) ? dp[k][i - 1] : 0;
                int j = prev[i];
                long w = arr[i][2];
                long take = ((j >= 0) ? dp[k - 1][j] : 0) + w;
                dp[k][i] = Math.max(skip, take);
            }
        }
        
        // Reconstruct lexicographically smallest set via memoized recursion
        Result[][] memo = new Result[K + 1][n];
        Result result = solve(K, n - 1, arr, prev, memo);
        
        int[] out = new int[result.indices.size()];
        for (int i = 0; i < out.length; i++) out[i] = result.indices.get(i);
        return out;
    }
    
    private static class Result {
        long score;
        List<Integer> indices;
        Result(long score, List<Integer> indices) {
            this.score = score;
            this.indices = indices;
        }
    }
    
    private Result solve(int k, int i, int[][] arr, int[] prev, Result[][] memo) {
        if (i < 0 || k == 0) return new Result(0, new ArrayList<>());
        if (memo[k][i] != null) return memo[k][i];
        
        Result skip = solve(k, i - 1, arr, prev, memo);
        int j = prev[i];
        long w = arr[i][2];
        Result sub = solve(k - 1, j, arr, prev, memo);
        
        List<Integer> takeIndices = new ArrayList<>(sub.indices);
        takeIndices.add(arr[i][3]);
        Collections.sort(takeIndices);
        Result takeObj = new Result(sub.score + w, takeIndices);
        
        Result res;
        if (takeObj.score > skip.score) {
            res = takeObj;
        } else if (takeObj.score < skip.score) {
            res = skip;
        } else {
            res = betterSet(takeIndices, skip.indices) ? takeObj : skip;
        }
        
        memo[k][i] = res;
        return res;
    }
    
    // Returns true if a is lexicographically smaller than b
    private boolean betterSet(List<Integer> a, List<Integer> b) {
        int len = Math.min(a.size(), b.size());
        for (int i = 0; i < len; i++) {
            if (!a.get(i).equals(b.get(i))) return a.get(i) < b.get(i);
        }
        return a.size() < b.size();
    }
}