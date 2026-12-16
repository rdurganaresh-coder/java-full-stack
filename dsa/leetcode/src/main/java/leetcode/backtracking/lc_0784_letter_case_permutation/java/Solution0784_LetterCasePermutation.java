package leetcode.backtracking.lc_0784_letter_case_permutation.java;

// Problem: Letter Case Permutation
// Approach 1/1: 💯✅Understanding The Recursion Logic✅🚀& Problem pattern🔥✔| JAVA 🍵| PYTHON🐍 | C++ ©| JAVASCRIPT✔
// Source: https://leetcode.com/problems/letter-case-permutation/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #784 - Letter Case Permutation (Medium)
 *
 * Given a string s, you can transform every letter individually to be lowercase or uppercase to create
 * another string.
 *
 * Return a list of all possible strings we could create. Return the output in any order.
 *
 * Example 1:
 *
 * Input: s = "a1b2"
 * Output: ["a1b2","a1B2","A1b2","A1B2"]
 *
 * Example 2:
 *
 * Input: s = "3z4"
 * Output: ["3z4","3Z4"]
 *
 * Constraints:
 *
 * - 1 <= s.length <= 12
 *
 * - s consists of lowercase English letters, uppercase English letters, and digits.
 */
public class Solution0784_LetterCasePermutation {
    public List<String> letterCasePermutation(String s) {
        List<String> result = new ArrayList<>();
        backtrack("", s, result);
        return result;
    }

    private void backtrack(String output, String input, List<String> result) {
        if (input.isEmpty()) {
            result.add(output);
            return;
        }
        char c = input.charAt(0);
        String remaining = input.substring(1);
        if (Character.isDigit(c)) {
            backtrack(output + c, remaining, result);
        } else {
            backtrack(output + Character.toLowerCase(c), remaining, result);
            backtrack(output + Character.toUpperCase(c), remaining, result);
        }
    }
}
