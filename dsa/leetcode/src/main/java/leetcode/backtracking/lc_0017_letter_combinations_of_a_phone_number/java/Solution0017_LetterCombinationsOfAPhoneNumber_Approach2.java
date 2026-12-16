package leetcode.backtracking.lc_0017_letter_combinations_of_a_phone_number.java;

// Problem: Letter Combinations of a Phone Number
// Approach 2/2: NeetCode Optimal Java
// Source: https://leetcode.com/problems/letter-combinations-of-a-phone-number/

import java.util.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * [PROBLEM STATEMENT]
 * #17 - Letter Combinations of a Phone Number (Medium)
 *
 * Given a string containing digits from 2-9 inclusive, return all possible letter combinations that the
 * number could represent. Return the answer in any order.
 *
 * A mapping of digits to letters (just like on the telephone buttons) is given below. Note that 1 does not
 * map to any letters.
 *
 * Example 1:
 *
 * Input: digits = "23"
 * Output: ["ad","ae","af","bd","be","bf","cd","ce","cf"]
 *
 * Example 2:
 *
 * Input: digits = "2"
 * Output: ["a","b","c"]
 *
 * Constraints:
 *
 * - 1 <= digits.length <= 4
 *
 * - digits[i] is a digit in the range ['2', '9'].
 */
public class Solution0017_LetterCombinationsOfAPhoneNumber_Approach2 {

    private Map<Character, String> digitToChar = Map.of(
        '2',
        "abc",
        '3',
        "def",
        '4',
        "ghi",
        '5',
        "jkl",
        '6',
        "mno",
        '7',
        "pqrs",
        '8',
        "tuv",
        '9',
        "wxyz"
    );

    public List<String> letterCombinations(String digits) {
        if (digits.length() == 0) {
            return new ArrayList();
        }

        List<String> ans = new ArrayList();
        String cur = "";
        backtrack(digits, ans, cur, 0);
        return ans;
    }

    public void backtrack(
        String digits,
        List<String> ans,
        String cur,
        int index
    ) {
        if (cur.length() == digits.length()) {
            ans.add(cur);
            return;
        } else if (index >= digits.length()) {
            return;
        } else {
            String digit = digitToChar.get(digits.charAt(index));
            for (char c : digit.toCharArray()) {
                backtrack(digits, ans, cur + c, index + 1);
            }
        }
    }
}
