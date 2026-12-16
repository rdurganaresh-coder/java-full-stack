package leetcode.strings.lc_1805_number_of_different_integers_in_a_string.java;

// Problem: Number of Different Integers in a String
// Approach 1/1: ✅ Fast and Clear with Iterations in Tables and Step-by-Step Explanations
// Source: https://leetcode.com/problems/number-of-different-integers-in-a-string/

import java.util.*;

import java.math.BigInteger; // Import the BigInteger class - we'll need it for potentially large numbers

/**
 * [PROBLEM STATEMENT]
 * #1805 - Number of Different Integers in a String (Easy)
 *
 * You are given a string word that consists of digits and lowercase English letters.
 *
 * You will replace every non-digit character with a space. For example, "a123bc34d8ef34" will become " 123
 * 34 8  34". Notice that you are left with some integers that are separated by at least one space: "123",
 * "34", "8", and "34".
 *
 * Return the number of different integers after performing the replacement operations on word.
 *
 * Two integers are considered different if their decimal representations without any leading zeros are
 * different.
 *
 * Example 1:
 *
 * Input: word = "a123bc34d8ef34"
 * Output: 3
 * Explanation: The three different integers are "123", "34", and "8". Notice that "34" is only counted once.
 *
 * Example 2:
 *
 * Input: word = "leet1234code234"
 * Output: 2
 *
 * Example 3:
 *
 * Input: word = "a1b01c001"
 * Output: 1
 * Explanation: The three integers "1", "01", and "001" all represent the same integer because
 * the leading zeros are ignored when comparing their decimal values.
 *
 * Constraints:
 *
 * - 1 <= word.length <= 1000
 *
 * - word consists of digits and lowercase English letters.
 */
public class Solution1805_NumberOfDifferentIntegersInAString {
    public int numDifferentIntegers(String word) {
        Set<BigInteger> set = new HashSet<>(); // 👵🏼 We create a set to store the unique numbers. A set is like a special container that only holds one of each item (no duplicates!). We use BigInteger because our numbers might be huge.
        String currNum = ""; // This variable will hold the current number we're building as we go through the string.

        for (int i = 0; i < word.length(); i++) { // 🚶‍♀️ We start a loop that goes through each character in the input string 'word'.
            char c = word.charAt(i); // We grab the current character and call it 'c'.
            StringBuilder currNumB = new StringBuilder(); // We initialize string builder to store the number.
            
            while (i < word.length() && Character.isDigit(c)) { // 🤓 This is the core! While we're still within the string *and* the current character 'c' is a digit (0-9)...
                currNumB.append(c); // ...we add the digit to our current number ('currNum').
                i++; if (i < word.length()) c = word.charAt(i); // We move to the next character in the string. It is to prevent errors.
            }
            currNum = currNumB.toString(); //Convert the number builder to string to replace the first zero.
            
            if (!currNum.isEmpty()) { // If we actually found a number (it's not empty)...
                String numWz = currNum.replaceFirst("^0+", ""); // We remove leading zeros from our string, so "007" becomes "7". This is the secret sauce to make sure we only count "7" once.
                if (numWz.isEmpty()) { // If after removing the zeros the string is empty it means the string was "0000"
                    set.add(BigInteger.ZERO); // if after removing the zeros the string is "" we add the number zero
                } else {
                    set.add(new BigInteger(numWz)); // We convert the cleaned-up number (as a string) into a BigInteger (because numbers can be big), and we add it to our set.
                }
                currNum = ""; // Reset currNum for the next number.
            }
        }

        return set.size(); // Finally, we return the size of the set. This tells us how many unique numbers we found.  Ta-da! 🎉
    }
}
