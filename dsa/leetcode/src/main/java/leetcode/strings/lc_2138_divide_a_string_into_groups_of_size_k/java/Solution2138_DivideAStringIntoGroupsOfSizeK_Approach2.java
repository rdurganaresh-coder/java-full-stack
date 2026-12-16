package leetcode.strings.lc_2138_divide_a_string_into_groups_of_size_k.java;

// Problem: Divide a String Into Groups of Size k
// Approach 2/3: 3 Different Ways to Do this Question || Learn About Substring Function || Easy Clean Code, 100% Beat
// Source: https://leetcode.com/problems/divide-a-string-into-groups-of-size-k/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2138 - Divide a String Into Groups of Size k (Easy)
 *
 * A string s can be partitioned into groups of size k using the following procedure:
 *
 * - The first group consists of the first k characters of the string, the second group consists of the next
 * k characters of the string, and so on. Each element can be a part of exactly one group.
 *
 * - For the last group, if the string does not have k characters remaining, a character fill is used to
 * complete the group.
 *
 * Note that the partition is done so that after removing the fill character from the last group (if it
 * exists) and concatenating all the groups in order, the resultant string should be s.
 *
 * Given the string s, the size of each group k and the character fill, return a string array denoting the
 * composition of every group s has been divided into, using the above procedure.
 *
 * Example 1:
 *
 * Input: s = "abcdefghi", k = 3, fill = "x"
 * Output: ["abc","def","ghi"]
 * Explanation:
 * The first 3 characters "abc" form the first group.
 * The next 3 characters "def" form the second group.
 * The last 3 characters "ghi" form the third group.
 * Since all groups can be completely filled by characters from the string, we do not need to use fill.
 * Thus, the groups formed are "abc", "def", and "ghi".
 *
 * Example 2:
 *
 * Input: s = "abcdefghij", k = 3, fill = "x"
 * Output: ["abc","def","ghi","jxx"]
 * Explanation:
 * Similar to the previous example, we are forming the first three groups "abc", "def", and "ghi".
 * For the last group, we can only use the character 'j' from the string. To complete this group, we add 'x'
 * twice.
 * Thus, the 4 groups formed are "abc", "def", "ghi", and "jxx".
 *
 * Constraints:
 *
 * - 1 <= s.length <= 100
 *
 * - s consists of lowercase English letters only.
 *
 * - 1 <= k <= 100
 *
 * - fill is a lowercase English letter.
 */
public class Solution2138_DivideAStringIntoGroupsOfSizeK_Approach2 {
    public String[] divideString(String s, int k, char fill) {
        List<String> ans = new ArrayList<>();
        StringBuilder cur = new StringBuilder();

        for (int i = 0; i < s.length(); i++) {
            cur.append(s.charAt(i));

            if (cur.length() == k) {
                ans.add(cur.toString());
                cur.setLength(0); // reset the builder efficiently
            }
        }

        // Handle last group if it's not full
        if (cur.length() > 0) {
            while (cur.length() < k) {
                cur.append(fill);
            }
            ans.add(cur.toString());
        }

        // Convert the list to a String array
        return ans.toArray(new String[0]);
    }
}
