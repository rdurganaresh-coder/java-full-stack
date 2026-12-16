package leetcode.strings.lc_1737_change_minimum_characters_to_satisfy_one_of_three_conditions.java;

// Problem: Change Minimum Characters to Satisfy One of Three Conditions
// Approach 2/2: Java | javaScript | TypeScript | C++ | C# | kotlin | Go Solution
// Source: https://leetcode.com/problems/change-minimum-characters-to-satisfy-one-of-three-conditions/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1737 - Change Minimum Characters to Satisfy One of Three Conditions (Medium)
 *
 * You are given two strings a and b that consist of lowercase letters. In one operation, you can change any
 * character in a or b to any lowercase letter.
 *
 * Your goal is to satisfy one of the following three conditions:
 *
 * - Every letter in a is strictly less than every letter in b in the alphabet.
 *
 * - Every letter in b is strictly less than every letter in a in the alphabet.
 *
 * - Both a and b consist of only one distinct letter.
 *
 * Return the minimum number of operations needed to achieve your goal.
 *
 * Example 1:
 *
 * Input: a = "aba", b = "caa"
 * Output: 2
 * Explanation: Consider the best way to make each condition true:
 * 1) Change b to "ccc" in 2 operations, then every letter in a is less than every letter in b.
 * 2) Change a to "bbb" and b to "aaa" in 3 operations, then every letter in b is less than every letter in a.
 * 3) Change a to "aaa" and b to "aaa" in 2 operations, then a and b consist of one distinct letter.
 * The best way was done in 2 operations (either condition 1 or condition 3).
 *
 * Example 2:
 *
 * Input: a = "dabadd", b = "cda"
 * Output: 3
 * Explanation: The best way is to make condition 1 true by changing b to "eee".
 *
 * Constraints:
 *
 * - 1 <= a.length, b.length <= 10^5
 *
 * - a and b consist only of lowercase letters.
 */
public class Solution1737_ChangeMinimumCharactersToSatisfyOneOfThreeConditions_Approach2 {

    private static final int ALPHABET_SIZE = 26;

    public int minCharacters(String first, String second) {
        int[] frequencyFirst = countFrequency(first.toCharArray());
        int[] frequencySecond = countFrequency(second.toCharArray());

        int minChanges = Integer.MAX_VALUE;

        minChanges = Math.min(minChanges,
                minChangesToMakeAllLettersInBothStringsEqual(frequencyFirst, first.length(), frequencySecond, second.length()));

        minChanges = Math.min(minChanges,
                minChangesToMakeAllLettersInOneStringSmaller(frequencyFirst, frequencySecond));

        minChanges = Math.min(minChanges,
                minChangesToMakeAllLettersInOneStringSmaller(frequencySecond, frequencyFirst));

        return minChanges;
    }

    private static int[] countFrequency(char[] input) {
        int[] frequency = new int[ALPHABET_SIZE];

        for (char letter : input) {
            ++frequency[letter - 'a'];
        }
        return frequency;
    }

    private static int minChangesToMakeAllLettersInBothStringsEqual(int[] frequencyFirst, int lengthFirst, int[] frequencySecond, int lengthSecond) {
        int minChanges = Integer.MAX_VALUE;

        for (char letter = 'a'; letter <= 'z'; ++letter) {
            int changesFirst = lengthFirst - frequencyFirst[letter - 'a'];
            int changesSecond = lengthSecond - frequencySecond[letter - 'a'];
            minChanges = Math.min(minChanges, changesFirst + changesSecond);
        }
        return minChanges;
    }

    private static int minChangesToMakeAllLettersInOneStringSmaller(int[] frequencyToMakeSmaller, int[] frequencyToMakeLarger) {
        int minChanges = Integer.MAX_VALUE;

        for (char letter = 'a'; letter < 'z'; ++letter) {
            int changesToMakeSmaller = 0;
            for (char current = (char) (letter + 1); current <= 'z'; ++current) {
                changesToMakeSmaller += frequencyToMakeSmaller[current - 'a'];
            }

            int changesToMakeLarger = 0;
            for (char current = 'a'; current <= letter; ++current) {
                changesToMakeLarger += frequencyToMakeLarger[current - 'a'];
            }
            minChanges = Math.min(minChanges, changesToMakeSmaller + changesToMakeLarger);
        }
        return minChanges;
    }
}
