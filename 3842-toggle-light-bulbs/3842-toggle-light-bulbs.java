class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        int[] freq = new int[101];

        for (int b : bulbs) {
            freq[b]++;
        }

        List<Integer> res = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (freq[i] % 2 == 1) res.add(i);
        }

        return res;
    }
}