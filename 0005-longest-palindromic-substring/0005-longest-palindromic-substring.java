class Solution {
    public String longestPalindrome(String s) {
        if (s == null || s.length() < 1) 
            return "";
        
        int start = 0;
        int end = 0;
        
        for (int i = 0; i < s.length(); i++) {
            // Check for odd length palindrome (center is s[i])
            int len1 = expandAroundCenter(s, i, i);
            // Check for even length palindrome (center is between s[i] and s[i+1])
            int len2 = expandAroundCenter(s, i, i + 1);
            
            // Take the maximum of the two
            int len = Math.max(len1, len2);
            
            // Update start and end if we found a longer palindrome
            if (len > end - start) {
                // Calculate the new start and end indices
                // If len is odd: start = i - len/2
                // If len is even: start = i - (len/2 - 1)
                // The formula below works for both cases:
                start = i - (len - 1) / 2;
                end = i + len / 2;
            }
        }
        
        return s.substring(start, end + 1);
    }
    
    private int expandAroundCenter(String s, int left, int right) {
        // Expand while pointers are in bounds and characters match
        while (left >= 0 && right < s.length() && s.charAt(left) == s.charAt(right)) {
            left--;
            right++;
        }
        // Return the length of the palindrome found
        // (right - 1) - (left + 1) + 1 = right - left - 1
        return right - left - 1;
    }
}