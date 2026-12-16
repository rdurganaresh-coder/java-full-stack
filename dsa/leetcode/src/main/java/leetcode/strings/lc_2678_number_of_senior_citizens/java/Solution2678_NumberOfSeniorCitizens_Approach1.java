package leetcode.strings.lc_2678_number_of_senior_citizens.java;

// Problem: Number of Senior Citizens
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/number-of-senior-citizens/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2678 - Number of Senior Citizens (Easy)
 *
 * You are given a 0-indexed array of strings details. Each element of details provides information about a
 * given passenger compressed into a string of length 15. The system is such that:
 *
 * - The first ten characters consist of the phone number of passengers.
 *
 * - The next character denotes the gender of the person.
 *
 * - The following two characters are used to indicate the age of the person.
 *
 * - The last two characters determine the seat allotted to that person.
 *
 * Return the number of passengers who are strictly more than 60 years old.
 *
 * Example 1:
 *
 * Input: details = ["7868190130M7522","5303914400F9211","9273338290F4010"]
 * Output: 2
 * Explanation: The passengers at indices 0, 1, and 2 have ages 75, 92, and 40. Thus, there are 2 people who
 * are over 60 years old.
 *
 * Example 2:
 *
 * Input: details = ["1313579440F2036","2921522980M5644"]
 * Output: 0
 * Explanation: None of the passengers are older than 60.
 *
 * Constraints:
 *
 * - 1 <= details.length <= 100
 *
 * - details[i].length == 15
 *
 * - details[i] consists of digits from '0' to '9'.
 *
 * - details[i][10] is either 'M' or 'F' or 'O'.
 *
 * - The phone numbers and seat numbers of the passengers are distinct.
 */
public class Solution2678_NumberOfSeniorCitizens_Approach1 {

    public int countSeniors(String[] details) {
        int seniorCount = 0;

        // Iterate through each passenger's details
        for (String passengerInfo : details) {
            // Extract the age from the passengerInfo string
            // Age is located at index 11 and 12 (2 characters)
            int age = Integer.parseInt(passengerInfo.substring(11, 13));

            // Check if the passenger is a senior (strictly over 60 years old)
            if (age > 60) {
                seniorCount++;
            }
        }

        return seniorCount;
    }
}
