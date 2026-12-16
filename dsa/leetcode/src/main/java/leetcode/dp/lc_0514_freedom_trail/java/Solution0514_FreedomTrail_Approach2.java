package leetcode.dp.lc_0514_freedom_trail.java;

// Problem: Freedom Trail
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/freedom-trail/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #514 - Freedom Trail (Hard)
 *
 * In the video game Fallout 4, the quest "Road to Freedom" requires players to reach a metal dial called
 * the "Freedom Trail Ring" and use the dial to spell a specific keyword to open the door.
 *
 * Given a string ring that represents the code engraved on the outer ring and another string key that
 * represents the keyword that needs to be spelled, return the minimum number of steps to spell all the
 * characters in the keyword.
 *
 * Initially, the first character of the ring is aligned at the "12:00" direction. You should spell all the
 * characters in key one by one by rotating ring clockwise or anticlockwise to make each character of the
 * string key aligned at the "12:00" direction and then by pressing the center button.
 *
 * At the stage of rotating the ring to spell the key character key[i]:
 *
 * - You can rotate the ring clockwise or anticlockwise by one place, which counts as one step. The final
 * purpose of the rotation is to align one of ring's characters at the "12:00" direction, where this
 * character must equal key[i].
 *
 * - If the character key[i] has been aligned at the "12:00" direction, press the center button to spell,
 * which also counts as one step. After the pressing, you could begin to spell the next character in the key
 * (next stage). Otherwise, you have finished all the spelling.
 *
 * Example 1:
 *
 * Input: ring = "godding", key = "gd"
 * Output: 4
 * Explanation:
 * For the first key character 'g', since it is already in place, we just need 1 step to spell this character.
 * For the second key character 'd', we need to rotate the ring "godding" anticlockwise by two steps to make
 * it become "ddinggo".
 * Also, we need 1 more step for spelling.
 * So the final output is 4.
 *
 * Example 2:
 *
 * Input: ring = "godding", key = "godding"
 * Output: 13
 *
 * Constraints:
 *
 * - 1 <= ring.length, key.length <= 100
 *
 * - ring and key consist of only lower case English letters.
 *
 * - It is guaranteed that key could always be spelled by rotating ring.
 */
public class Solution0514_FreedomTrail_Approach2 {
    private static final int MAX = Integer.MAX_VALUE;

    public int findRotateSteps(String ring, String key) {
        Map<Pair<Integer, Integer>, Integer> bestSteps = new HashMap<>();
        return tryLock(0, 0, ring, key, MAX, bestSteps);
    }

    // Find the minimum steps between two indexes of ring
    private int countSteps(int curr, int next, int ringLength) {
        int stepsBetween = Math.abs(curr - next);
        int stepsAround = ringLength - stepsBetween;
        return Math.min(stepsBetween, stepsAround);
    }

    public int tryLock(int ringIndex, int keyIndex, String ring, String key, int minSteps,
            Map<Pair<Integer, Integer>, Integer> bestSteps) {
        // If we have already calculated this sub-problem, return the result
        if (bestSteps.containsKey(new Pair<>(ringIndex, keyIndex))) {
            return bestSteps.get(new Pair<>(ringIndex, keyIndex));
        }
        // If we reach the end of the key, it has been spelled
        if (keyIndex == key.length()) {
            return 0;
        }
        // For each occurrence of the character at keyIndex of key in ring
        // Calculate and save the minimum steps to that character from the ringIndex of ring
        for (int charIndex = 0; charIndex < ring.length(); charIndex++) {
            if (ring.charAt(charIndex) == key.charAt(keyIndex)) {
                int totalSteps = countSteps(ringIndex, charIndex, ring.length()) + 1
                                            + tryLock(charIndex, keyIndex + 1, ring, key, MAX, bestSteps);
                minSteps = Math.min(minSteps, totalSteps);
                bestSteps.put(new Pair<>(ringIndex, keyIndex), minSteps);
            }
        }
        return minSteps;
    }
}
