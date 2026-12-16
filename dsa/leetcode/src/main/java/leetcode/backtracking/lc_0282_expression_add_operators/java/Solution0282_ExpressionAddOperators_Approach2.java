package leetcode.backtracking.lc_0282_expression_add_operators.java;

// Problem: Expression Add Operators
// Approach 2/2: Backtracking template | Explained
// Source: https://leetcode.com/problems/expression-add-operators/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #282 - Expression Add Operators (Hard)
 *
 * Given a string num that contains only digits and an integer target, return all possibilities to insert
 * the binary operators '+', '-', and/or '*' between the digits of num so that the resultant expression
 * evaluates to the target value.
 *
 * Note that operands in the returned expressions should not contain leading zeros.
 *
 * Note that a number can contain multiple digits.
 *
 * Example 1:
 *
 * Input: num = "123", target = 6
 * Output: ["1*2*3","1+2+3"]
 * Explanation: Both "1*2*3" and "1+2+3" evaluate to 6.
 *
 * Example 2:
 *
 * Input: num = "232", target = 8
 * Output: ["2*3+2","2+3*2"]
 * Explanation: Both "2*3+2" and "2+3*2" evaluate to 8.
 *
 * Example 3:
 *
 * Input: num = "3456237490", target = 9191
 * Output: []
 * Explanation: There are no expressions that can be created from "3456237490" to evaluate to 9191.
 *
 * Constraints:
 *
 * - 1 <= num.length <= 10
 *
 * - num consists of only digits.
 *
 * - -2^31 <= target <= 2^31 - 1
 */
public class Solution0282_ExpressionAddOperators_Approach2 {
    public List<String> addOperators(String num, int target) {
    	var result = new ArrayList<String>();
    	backtrack(num, target, 0, result, "", 0, 0);
    	return result;
    }
    
    private void backtrack(String num, int target, int start, List<String> result, String expression, long valueYet, long previousNumber) {
        if (start == num.length() && valueYet == target) {
            result.add(expression);
            return;
        }
        
        var i = start;
    
        // for each choice
        while (i < num.length()) {
            // Only 0 can have a leading zero, every other number with a leading zero would be invalid
            if (isLeadingZero(num, start, i))
                return;
    
            i++;
            var current = Long.parseLong(num.substring(start, i));
            // choose-explore-unchoose
            if (start == 0) {
                backtrack(num, target, i, result, expression + current, current, current);
            } else {
                backtrack(num, target, i, result, expression + "+" + current, valueYet + current, current);
                backtrack(num, target, i, result, expression + "-" + current, valueYet - current, -current);
    
                var newValue = (valueYet - previousNumber) + (previousNumber * current);
                backtrack(num, target, i, result, expression + "*" + current, newValue, previousNumber * current);
            }
        }
    }
    
    private boolean isLeadingZero(String num, int start, int i) {
        return i != start && num.charAt(start) == '0';
    }
}
