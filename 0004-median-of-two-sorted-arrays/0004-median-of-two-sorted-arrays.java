class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        // 1. Create a new array with the combined size
        int[] merged = new int[nums1.length + nums2.length];
        
        // 2. Copy elements from both arrays
        int i = 0;
        for (int num : nums1) merged[i++] = num;
        for (int num : nums2) merged[i++] = num;
        
        // 3. Sort the merged array
        java.util.Arrays.sort(merged);
        
        // 4. Find the median
        int n = merged.length;
        if (n % 2 == 0) {
            // Even: average of the two middle elements
            return (merged[n/2 - 1] + merged[n/2]) / 2.0;
        } else {
            // Odd: the middle element
            return merged[n/2];
        }
    }
}