package leetcode.arrays.lc_3039_apply_operations_to_make_string_empty.java;

// Problem: Apply Operations to Make String Empty
// Approach 1/1: Easy Java solution using hashmap 
// Source: https://leetcode.com/problems/apply-operations-to-make-string-empty/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3039 - Apply Operations to Make String Empty (Medium)
 *
 * You are given a string s.
 *
 * Consider performing the following operation until s becomes empty:
 *
 * - For every alphabet character from 'a' to 'z', remove the first occurrence of that character in s (if it
 * exists).
 *
 * For example, let initially s = "aabcbbca". We do the following operations:
 *
 * - Remove the underlined characters s = "aabcbbca". The resulting string is s = "abbca".
 *
 * - Remove the underlined characters s = "abbca". The resulting string is s = "ba".
 *
 * - Remove the underlined characters s = "ba". The resulting string is s = "".
 *
 * Return the value of the string s right before applying the last operation. In the example above, answer
 * is "ba".
 *
 * Example 1:
 *
 * Input: s = "aabcbbca"
 * Output: "ba"
 * Explanation: Explained in the statement.
 *
 * Example 2:
 *
 * Input: s = "abcd"
 * Output: "abcd"
 * Explanation: We do the following operation:
 * - Remove the underlined characters s = "abcd". The resulting string is s = "".
 * The string just before the last operation is "abcd".
 *
 * Constraints:
 *
 * - 1 <= s.length <= 5 * 10^5
 *
 * - s consists only of lowercase English letters.
 */
public class Solution3039_ApplyOperationsToMakeStringEmpty {
    public String lastNonEmptyString(String s) {

        HashMap<Character, ArrayList<Integer>> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            if (!map.containsKey(s.charAt(i))) {
                ArrayList<Integer> list = new ArrayList<>();
                list.add(i);
                map.put(s.charAt(i), list);

            } else {
                map.get(s.charAt(i)).add(i);
            }
        }
        int mF = 0;
        int c = 0;
        for (Map.Entry<Character, ArrayList<Integer>> ele : map.entrySet()) {
            mF = Math.max(mF, ele.getValue().size());

        }

        Iterator<Map.Entry<Character, ArrayList<Integer>>> it = map.entrySet().iterator();

        while (it.hasNext()) {
            Map.Entry<Character, ArrayList<Integer>> ele = it.next();
            if (mF == ele.getValue().size()) {
                c++;
            } else {
                it.remove();
            }
        }
         StringBuilder sb = new StringBuilder();

        for (int i = s.length() - 1; i >= 0; i--) {
            char ch = s.charAt(i);

            if (map.containsKey(ch)) {
                sb.append(ch);
                map.remove(ch);
            }

            if (sb.length() == c) {
                break;
            }
        }

        return sb.reverse().toString();
    }
}
