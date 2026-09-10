import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<List<Integer>> generate(int numRows) {
        List<List<Integer>> triangle = new ArrayList<>();

        // Iterate for each row from 0 to numRows-1
        for (int i = 0; i < numRows; i++) {
            // Create the current row. 
            // The i-th row has i + 1 elements.
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j <= i; j++) {
                // First and last elements are always 1
                if (j == 0 || j == i) {
                    row.add(1);
                } else {
                    // Inner elements are sum of the two elements directly above
                    // prevRow is the row we just added to 'triangle'
                    List<Integer> prevRow = triangle.get(i - 1);
                    int sum = prevRow.get(j - 1) + prevRow.get(j);
                    row.add(sum);
                }
            }
            triangle.add(row);
        }

        return triangle;
    }
}