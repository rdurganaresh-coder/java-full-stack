package leetcode.strings.lc_3522_calculate_score_after_performing_instructions.java;

// Problem: Calculate Score After Performing Instructions
// Approach 2/3: Calculate Score After Performing Instructions🚀🚀
// Source: https://leetcode.com/problems/calculate-score-after-performing-instructions/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3522 - Calculate Score After Performing Instructions (Medium)
 *
 * You are given two arrays, instructions and values, both of size n.
 *
 * You need to simulate a process based on the following rules:
 *
 * - You start at the first instruction at index i = 0 with an initial score of 0.
 *
 * - If instructions[i] is "add":
 *
 * - Add values[i] to your score.
 *
 * - Move to the next instruction (i + 1).
 *
 * - If instructions[i] is "jump":
 *
 * - Move to the instruction at index (i + values[i]) without modifying your score.
 *
 * The process ends when you either:
 *
 * - Go out of bounds (i.e., i < 0 or i >= n), or
 *
 * - Attempt to revisit an instruction that has been previously executed. The revisited instruction is not
 * executed.
 *
 * Return your score at the end of the process.
 *
 * Example 1:
 *
 * Input: instructions = ["jump","add","add","jump","add","jump"], values = [2,1,3,1,-2,-3]
 *
 * Output: 1
 *
 * Explanation:
 *
 * Simulate the process starting at instruction 0:
 *
 * - At index 0: Instruction is "jump", move to index 0 + 2 = 2.
 *
 * - At index 2: Instruction is "add", add values[2] = 3 to your score and move to index 3. Your score becomes 3.
 *
 * - At index 3: Instruction is "jump", move to index 3 + 1 = 4.
 *
 * - At index 4: Instruction is "add", add values[4] = -2 to your score and move to index 5. Your score
 * becomes 1.
 *
 * - At index 5: Instruction is "jump", move to index 5 + (-3) = 2.
 *
 * - At index 2: Already visited. The process ends.
 *
 * Example 2:
 *
 * Input: instructions = ["jump","add","add"], values = [3,1,1]
 *
 * Output: 0
 *
 * Explanation:
 *
 * Simulate the process starting at instruction 0:
 *
 * - At index 0: Instruction is "jump", move to index 0 + 3 = 3.
 *
 * - At index 3: Out of bounds. The process ends.
 *
 * Example 3:
 *
 * Input: instructions = ["jump"], values = [0]
 *
 * Output: 0
 *
 * Explanation:
 *
 * Simulate the process starting at instruction 0:
 *
 * - At index 0: Instruction is "jump", move to index 0 + 0 = 0.
 *
 * - At index 0: Already visited. The process ends.
 *
 * Constraints:
 *
 * - n == instructions.length == values.length
 *
 * - 1 <= n <= 10^5
 *
 * - instructions[i] is either "add" or "jump".
 *
 * - -10^5 <= values[i] <= 10^5
 */
public class Solution3522_CalculateScoreAfterPerformingInstructions_Approach2 {
    public long calculateScore(String[] instructions, int[] values) {
        // Get the number of instructions
        int dora = instructions.length;

        // Create a boolean array to mark visited instructions
        boolean[] nobita = new boolean[dora];

        // Initialize the score
        long arigato = 0;

        // Start from the first instruction (index 0)
        int imu = 0;

        // Continue while the index is within bounds and not yet visited
        while (imu >= 0 && imu < dora && !nobita[imu]) {
            // Mark current instruction as visited
            nobita[imu] = true;

            // If the instruction is "add"
            if (instructions[imu].equals("add")) {
                // Add the value at current index to the score
                arigato += values[imu];

                // Move to the next instruction
                imu++;
            }
            // If the instruction is "jump"
            else if (instructions[imu].equals("jump")) {
                // Jump to the instruction at index (current index + value)
                imu += values[imu];
            }
        }

        // Return the final score after process ends
        return arigato;
    }
}
