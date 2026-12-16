package leetcode.math_bits.lc_0391_perfect_rectangle.java;

// Problem: Perfect Rectangle
// Approach 3/3: Java | Line Sweep | Beats 82%
// Source: https://leetcode.com/problems/perfect-rectangle/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #391 - Perfect Rectangle (Hard)
 *
 * Given an array rectangles where rectangles[i] = [x_i, y_i, a_i, b_i] represents an axis-aligned
 * rectangle. The bottom-left point of the rectangle is (x_i, y_i) and the top-right point of it is (a_i,
 * b_i).
 *
 * Return true if all the rectangles together form an exact cover of a rectangular region.
 *
 * Example 1:
 *
 * Input: rectangles = [[1,1,3,3],[3,1,4,2],[3,2,4,4],[1,3,2,4],[2,3,3,4]]
 * Output: true
 * Explanation: All 5 rectangles together form an exact cover of a rectangular region.
 *
 * Example 2:
 *
 * Input: rectangles = [[1,1,2,3],[1,3,2,4],[3,1,4,2],[3,2,4,4]]
 * Output: false
 * Explanation: Because there is a gap between the two rectangular regions.
 *
 * Example 3:
 *
 * Input: rectangles = [[1,1,3,3],[3,1,4,2],[1,3,2,4],[2,2,4,4]]
 * Output: false
 * Explanation: Because two of the rectangles overlap with each other.
 *
 * Constraints:
 *
 * - 1 <= rectangles.length <= 2 * 10^4
 *
 * - rectangles[i].length == 4
 *
 * - -10^5 <= x_i < a_i <= 10^5
 *
 * - -10^5 <= y_i < b_i <= 10^5
 */
public class Solution0391_PerfectRectangle_Approach3 {
    private int lineSweep(int n, int[][] arr, int idx, List<List<Integer>> ranges){
        int curr_y = arr[idx][0], tmp[] = new int[]{arr[idx][1], arr[idx][2]};
        idx++;
        for(; idx < n && curr_y == arr[idx][0]; idx++){
            if(arr[idx][1] < tmp[1]) return -1;
            if(tmp[1] == arr[idx][1]) {
                tmp[1] = arr[idx][2];
                continue;
            } else {
                ranges.add(List.of(tmp[0], tmp[1]));
                tmp = new int[]{arr[idx][1], arr[idx][2]};
            }
        }

        ranges.add(List.of(tmp[0], tmp[1]));
        return idx;
    }
    public boolean isRectangleCover(int[][] A) {
        int n = A.length, idx = 0, start[][] = new int[n][], end[][] = new int[n][];
        for(int[] a: A){
            start[idx] = new int[]{a[1], a[0], a[2]};
            end[idx++] = new int[]{a[3], a[0], a[2]};
        }

        Comparator<int[]> sortComparator = 
            (a, b) -> a[0] == b[0] ? Integer.compare(a[1], b[1]) : Integer.compare(a[0], b[0]);
        Arrays.sort(start, sortComparator);
        Arrays.sort(end, sortComparator);

        int stIdx = 0, enIdx = 0;
        List<List<Integer>> stRanges = new ArrayList<>(), enRanges = new ArrayList<>();

        stIdx = lineSweep(n, start, stIdx, stRanges);
        if(stIdx == -1 || stRanges.size() > 1) return false;

        while(stIdx < n){
            int curr_y = start[stIdx][0];
            stRanges.clear();
            stIdx = lineSweep(n, start, stIdx, stRanges);
            if(stIdx == -1) return false;
            
            if(curr_y != end[enIdx][0]) return false;
            enRanges.clear();
            enIdx = lineSweep(n, end, enIdx, enRanges);
            if(enIdx == -1) return false;

            if(!stRanges.equals(enRanges)) return false;
        }

        enRanges.clear();
        enIdx = lineSweep(n, end, enIdx, enRanges);
        if(enIdx == -1 || enRanges.size() > 1 || enIdx != n) return false;
        
        return true;
    }
}
