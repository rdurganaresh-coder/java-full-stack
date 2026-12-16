package leetcode.backtracking.lc_3211_generate_binary_strings_without_adjacent_zeros.java;

// Problem: Generate Binary Strings Without Adjacent Zeros
// Approach 1/1: Mohan's Solution🔥|| Generate Binary Strings Without Consecutive Zeros || Backtracking in Java
// Source: https://leetcode.com/problems/generate-binary-strings-without-adjacent-zeros/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3211 - Generate Binary Strings Without Adjacent Zeros (Medium)
 *
 * You are given a positive integer n.
 *
 * A binary string x is valid if all substrings of x of length 2 contain at least one "1".
 *
 * Return all valid strings with length n, in any order.
 *
 * Example 1:
 *
 * Input: n = 3
 *
 * Output: ["010","011","101","110","111"]
 *
 * Explanation:
 *
 * The valid strings of length 3 are: "010", "011", "101", "110", and "111".
 *
 * Example 2:
 *
 * Input: n = 1
 *
 * Output: ["0","1"]
 *
 * Explanation:
 *
 * The valid strings of length 1 are: "0" and "1".
 *
 * Constraints:
 *
 * - 1 <= n <= 18
 */
public class Solution3211_GenerateBinaryStringsWithoutAdjacentZeros {
    private void helper(int n,String val,List<String> ans){
        if(val.length()==n){
            ans.add(val);
            return;
        }
        helper(n,val+"1",ans);
        if(val.charAt(val.length()-1)!='0'){
            helper(n,val+"0",ans);
        }
    }
    public List<String> validStrings(int n) {
        List<String> ans=new ArrayList<>();
        helper(n,"0",ans);
        helper(n,"1",ans);
        return ans;
    }
}
