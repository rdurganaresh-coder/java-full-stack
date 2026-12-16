package leetcode.strings.lc_1496_path_crossing.java;

// Problem: Path Crossing
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/path-crossing/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1496 - Path Crossing (Easy)
 *
 * Given a string path, where path[i] = 'N', 'S', 'E' or 'W', each representing moving one unit north,
 * south, east, or west, respectively. You start at the origin (0, 0) on a 2D plane and walk on the path
 * specified by path.
 *
 * Return true if the path crosses itself at any point, that is, if at any time you are on a location you
 * have previously visited. Return false otherwise.
 *
 * Example 1:
 *
 * Input: path = "NES"
 * Output: false
 * Explanation: Notice that the path doesn't cross any point more than once.
 *
 * Example 2:
 *
 * Input: path = "NESWW"
 * Output: true
 * Explanation: Notice that the path visits the origin twice.
 *
 * Constraints:
 *
 * - 1 <= path.length <= 10^4
 *
 * - path[i] is either 'N', 'S', 'E', or 'W'.
 */
public class Solution1496_PathCrossing_Approach2 {
    public boolean isPathCrossing(String path) {
        Set<String> set = new HashSet<>();
        set.add("[0, 0]");
        int[] pos = {0, 0};
      
        for(char c: path.toCharArray()){
            if(c == 'N'){
                pos[1] += 1;
            }
            else if(c == 'S')
                pos[1] -= 1;
            else if(c == 'E')
                pos[0] += 1;
            else
                pos[0] -= 1;
            if(set.contains(Arrays.toString(pos)))
                return true;
            set.add(Arrays.toString(pos));
        }
        return false;
    }
}
