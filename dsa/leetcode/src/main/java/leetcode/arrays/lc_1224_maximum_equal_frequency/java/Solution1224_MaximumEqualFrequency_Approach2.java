package leetcode.arrays.lc_1224_maximum_equal_frequency.java;

// Problem: Maximum Equal Frequency
// Approach 2/2: Easy counting based solution [freq map + inverse freq map] by Pui Pui
// Source: https://leetcode.com/problems/maximum-equal-frequency/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1224 - Maximum Equal Frequency (Hard)
 *
 * Given an array nums of positive integers, return the longest possible length of an array prefix of nums,
 * such that it is possible to remove exactly one element from this prefix so that every number that has
 * appeared in it will have the same number of occurrences.
 *
 * If after removing one element there are no remaining elements, it's still considered that every appeared
 * number has the same number of ocurrences (0).
 *
 * Example 1:
 *
 * Input: nums = [2,2,1,1,5,3,3,5]
 * Output: 7
 * Explanation: For the subarray [2,2,1,1,5,3,3] of length 7, if we remove nums[4] = 5, we will get
 * [2,2,1,1,3,3], so that each number will appear exactly twice.
 *
 * Example 2:
 *
 * Input: nums = [1,1,1,2,2,2,3,3,3,4,4,4,5]
 * Output: 13
 *
 * Constraints:
 *
 * - 2 <= nums.length <= 10^5
 *
 * - 1 <= nums[i] <= 10^5
 */
public class Solution1224_MaximumEqualFrequency_Approach2 {

    public int maxEqualFreq(int[] nums) {
        // we can create a hashmap where the key will be the occurrence
        // and the value will be the count of the element.
        // we will also need to create another hashmap, which will contain
        // the frequency of the element in the nums array

        // was able to convert this frequency hashmap to a count array
        // for both inverse frequency map and frequency map

        // let me find the maximum element in nums
        int maxElement = 0;
        for (int el : nums) {
            maxElement = Math.max(maxElement, el);
        }

        int totalNums = nums.length;

        // this will store the frequency of each element in the map
        int[] frequencyMap = new int[maxElement + 1];

        // this will store the number of elements having the given frequency
        int[] inverseFrequencyMap = new int[totalNums + 1];


        int minFreq = Integer.MAX_VALUE, maxFreq = 0;

        // by default there will be at least a 1-length array
        // where if we remove the element from the array
        // the array will become empty and it can be considered
        // as if every number appeared 0 number of times.
        int bestLength = 1;

        int count = 0;  // count of unique frequencies in the arary

        for (int i = 0; i < totalNums; i++) {
            // let us update the hashMap
            int currentNumber = nums[i];

            // we get existing frequency of the current number
            int existingFreq = frequencyMap[currentNumber];
            frequencyMap[currentNumber]++;

            if (existingFreq > 0) {
                // we need to update the inverseFrequencyMap
                inverseFrequencyMap[existingFreq]--;
                // if frequency becomes 0, then we reduce count by 1
                if (inverseFrequencyMap[existingFreq] == 0) {
                    // here we update the minimum frequency
                    // because currently there are no elements
                    // that have frequency equal to the current minimum
                    // frequency, and it will be updated to the next existing frequency
                    if (existingFreq == minFreq) {
                        minFreq = existingFreq + 1;
                    }
                    count--;
                }
            }

            int newFreq = existingFreq + 1;
            // let us update the frequency map and inverseFrequency map with the new frequency
            if (inverseFrequencyMap[newFreq] == 0) {
                // we have encountered new frequency, so we increment count by 1
                count++;
            }

            // we update the inverse frequency by 1
            inverseFrequencyMap[newFreq]++;

            // we calculate the minimum and the maximum frequency
            minFreq = Math.min(minFreq, newFreq);
            maxFreq = Math.max(maxFreq, newFreq);
            
            // now there are 2 scenarios
            // if count is 1, then there are two cases
            // case 1: there are multiple elements, each unique element having frequency of 1 -> maxFrequency is 1
            // case 2: there is only one unique element in the array -> number of elements having maxFrequency is 1.
            if (count == 1 && (maxFreq == 1 || inverseFrequencyMap[maxFreq] == 1)) {
                bestLength = i + 1;
            } else if (count == 2) {
                // in case when the count is 2, which means there are two unique frequencies present.
                // then the following cases are considered.
                // case 1:  There is only one element having frequency of 1, so if I remove that element
                //          I get back all the elements, having the same frequency.
                // case 2:  There is only one element having max frequency `max`, and removing that element
                //          will lead to an introduction of a new frequency `max - 1`. Now this new frequency
                //          should be equal to `min`, so that after removal, all the unique elements in 
                //          the array have the same frequency.
                if (inverseFrequencyMap[1] == 1 
                        || inverseFrequencyMap[maxFreq] == 1 && maxFreq == minFreq + 1) {
                            // update the length here/
                    bestLength = i + 1;
                }
            }
        }

        // returning the length;
        return bestLength;
    }
}
