/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int lo = 1, hi = n;
        while (lo < hi) {
            int mid = lo + (hi - lo) / 2;   // avoids overflow
            if (isBadVersion(mid)) {
                hi = mid;                    // mid could be the first bad one
            } else {
                lo = mid + 1;                // mid is good, answer is after it
            }
        }
        return lo;                            // lo == hi == first bad version
    }
}