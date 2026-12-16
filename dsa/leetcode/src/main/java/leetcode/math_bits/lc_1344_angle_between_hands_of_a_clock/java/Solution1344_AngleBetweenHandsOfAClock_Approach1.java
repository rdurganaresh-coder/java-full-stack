package leetcode.math_bits.lc_1344_angle_between_hands_of_a_clock.java;

// Problem: Angle Between Hands of a Clock
// Approach 1/3: Trigonometry | Modular Time Approach | Beats 100%
// Source: https://leetcode.com/problems/angle-between-hands-of-a-clock/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1344 - Angle Between Hands of a Clock (Medium)
 *
 * Given two numbers, hour and minutes, return the smaller angle (in degrees) formed between the hour and
 * the minute hand.
 *
 * Answers within 10^-5 of the actual value will be accepted as correct.
 *
 * Example 1:
 *
 * Input: hour = 12, minutes = 30
 * Output: 165
 *
 * Example 2:
 *
 * Input: hour = 3, minutes = 30
 * Output: 75
 *
 * Example 3:
 *
 * Input: hour = 3, minutes = 15
 * Output: 7.5
 *
 * Constraints:
 *
 * - 1 <= hour <= 12
 *
 * - 0 <= minutes <= 59
 */
public class Solution1344_AngleBetweenHandsOfAClock_Approach1 {
public:
    double angleClock(int hour, int minutes) {
        double x = hour + minutes / 60.0;
        double diff = fmod(11.0 * x, 12.0);
        return min(diff, 12.0 - diff) * 30.0;
    }
};
