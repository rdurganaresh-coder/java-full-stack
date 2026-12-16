package leetcode.heaps.lc_1488_avoid_flood_in_the_city.java;

// Problem: Avoid Flood in The City
// Approach 3/3: 100% - [Medium Problem with Easy Approach ] with 5 Languages | C++ | Python3 | Java | JS | TS 
// Source: https://leetcode.com/problems/avoid-flood-in-the-city/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1488 - Avoid Flood in The City (Medium)
 *
 * Your country has 10^9 lakes. Initially, all the lakes are empty, but when it rains over the n^th lake,
 * the n^th lake becomes full of water. If it rains over a lake that is full of water, there will be a
 * flood. Your goal is to avoid floods in any lake.
 *
 * Given an integer array rains where:
 *
 * - rains[i] > 0 means there will be rains over the rains[i] lake.
 *
 * - rains[i] == 0 means there are no rains this day and you must choose one lake this day and dry it.
 *
 * Return an array ans where:
 *
 * - ans.length == rains.length
 *
 * - ans[i] == -1 if rains[i] > 0.
 *
 * - ans[i] is the lake you choose to dry in the ith day if rains[i] == 0.
 *
 * If there are multiple valid answers return any of them. If it is impossible to avoid flood return an
 * empty array.
 *
 * Notice that if you chose to dry a full lake, it becomes empty, but if you chose to dry an empty lake,
 * nothing changes.
 *
 * Example 1:
 *
 * Input: rains = [1,2,3,4]
 * Output: [-1,-1,-1,-1]
 * Explanation: After the first day full lakes are [1]
 * After the second day full lakes are [1,2]
 * After the third day full lakes are [1,2,3]
 * After the fourth day full lakes are [1,2,3,4]
 * There's no day to dry any lake and there is no flood in any lake.
 *
 * Example 2:
 *
 * Input: rains = [1,2,0,0,2,1]
 * Output: [-1,-1,2,1,-1,-1]
 * Explanation: After the first day full lakes are [1]
 * After the second day full lakes are [1,2]
 * After the third day, we dry lake 2. Full lakes are [1]
 * After the fourth day, we dry lake 1. There is no full lakes.
 * After the fifth day, full lakes are [2].
 * After the sixth day, full lakes are [1,2].
 * It is easy that this scenario is flood-free. [-1,-1,1,2,-1,-1] is another acceptable scenario.
 *
 * Example 3:
 *
 * Input: rains = [1,2,0,1,2]
 * Output: []
 * Explanation: After the second day, full lakes are  [1,2]. We have to dry one lake in the third day.
 * After that, it will rain over lakes [1,2]. It's easy to prove that no matter which lake you choose to dry
 * in the 3rd day, the other one will flood.
 *
 * Constraints:
 *
 * - 1 <= rains.length <= 10^5
 *
 * - 0 <= rains[i] <= 10^9
 */
public class Solution1488_AvoidFloodInTheCity_Approach3 {
    public int[] avoidFlood(int[] rains) {
        Map<Integer, Integer> last = new HashMap<>();
        Deque<Integer> q = new ArrayDeque<>();
        List<Integer> res = new ArrayList<>();
        for (int i = 0; i < rains.length; i++){
            int lake = rains[i];
            if (lake != 0){
                if (last.containsKey(lake)){
                    boolean found = false;
                    Iterator<Integer> it = q.iterator();
                    while (it.hasNext()){
                        int j = it.next();
                        if (j > last.get(lake)){
                            res.set(j, lake);
                            it.remove();
                            found = true;
                            break;
                        }
                    }
                    if (!found)
                        return new int[0];
                }
                res.add(-1);
                last.put(lake, i);
            } else {
                res.add(1);
                q.add(i);
            }
        }
        int[] ans = new int[res.size()];
        for (int i = 0; i < res.size(); i++){
            ans[i] = res.get(i);
        }
        return ans;
    }
}
