package leetcode.stacks_queues.lc_0385_mini_parser.java;

// Problem: Mini Parser
// Approach 1/1: beats 96%, using recursion and stack 
// Source: https://leetcode.com/problems/mini-parser/

import java.util.*;

/**
 * // This is the interface that allows for creating nested lists.
 * // You should not implement it, or speculate about its implementation
 * public interface NestedInteger {
 *     public NestedInteger();
 *     public NestedInteger(int value);
 *     public boolean isInteger();
 *     public Integer getInteger();
 *     public void setInteger(int value);
 *     public void add(NestedInteger ni);
 *     public List<NestedInteger> getList();
 * }
 */

/**
 * [PROBLEM STATEMENT]
 * #385 - Mini Parser (Medium)
 *
 * Given a string s represents the serialization of a nested list, implement a parser to deserialize it and
 * return the deserialized NestedInteger.
 *
 * Each element is either an integer or a list whose elements may also be integers or other lists.
 *
 * Example 1:
 *
 * Input: s = "324"
 * Output: 324
 * Explanation: You should return a NestedInteger object which contains a single integer 324.
 *
 * Example 2:
 *
 * Input: s = "[123,[456,[789]]]"
 * Output: [123,[456,[789]]]
 * Explanation: Return a NestedInteger object containing a nested list with 2 elements:
 * 1. An integer containing value 123.
 * 2. A nested list containing two elements:
 *     i.  An integer containing value 456.
 *     ii. A nested list with one element:
 *          a. An integer containing value 789
 *
 * Constraints:
 *
 * - 1 <= s.length <= 5 * 10^4
 *
 * - s consists of digits, square brackets "[]", negative sign '-', and commas ','.
 *
 * - s is the serialization of valid NestedInteger.
 *
 * - All the values in the input are in the range [-10^6, 10^6].
 */
public class Solution0385_MiniParser {

    public NestedInteger deserialize(String s) {

        NestedInteger ns = new NestedInteger();

        int n = s.length();
        int i = 0;

        // Whether current object represents a list
        boolean isList = false;

        // Ignore the outer closing bracket if this is a list
        int t = n;

        if (s.charAt(i) == '[') {
            isList = true;
            i++;
            t--;
        }

        StringBuilder sb = new StringBuilder();

        while (i < t) {

            char c = s.charAt(i);

            // Build the current integer
            if (Character.isDigit(c) || c == '-') {
                sb.append(c);
                i++;
            }

            // Integer completed
            else if (c == ',') {

                isList = true;

                if (sb.length() != 0) {
                    ns.add(new NestedInteger(Integer.parseInt(sb.toString())));
                }

                sb = new StringBuilder();
                i++;
            }

            // Nested list starts
            else if (c == '[') {

                isList = true;

                int count = 1;
                sb.append(c);
                i++;

                // Find the matching closing bracket
                while (count != 0 && i < t) {

                    c = s.charAt(i);
                    sb.append(c);

                    if (c == '[')
                        count++;
                    else if (c == ']')
                        count--;

                    i++;
                }

                // Recursively deserialize the nested list
                ns.add(deserialize(sb.toString()));

                sb = new StringBuilder();
            }
        }

        // Process the final number (if any)
        if (sb.length() != 0) {

            if (isList)
                ns.add(new NestedInteger(Integer.parseInt(sb.toString())));
            else
                ns.setInteger(Integer.parseInt(sb.toString()));
        }

        return ns;
    }
}
