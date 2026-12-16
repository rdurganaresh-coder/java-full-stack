package leetcode.two_pointers.lc_2337_move_pieces_to_obtain_a_string.java;

// Problem: Move Pieces to Obtain a String
// Approach 1/3: Official Editorial #1
// Source: https://leetcode.com/problems/move-pieces-to-obtain-a-string/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2337 - Move Pieces to Obtain a String (Medium)
 *
 * You are given two strings start and target, both of length n. Each string consists only of the characters
 * 'L', 'R', and '_' where:
 *
 * - The characters 'L' and 'R' represent pieces, where a piece 'L' can move to the left only if there is a
 * blank space directly to its left, and a piece 'R' can move to the right only if there is a blank space
 * directly to its right.
 *
 * - The character '_' represents a blank space that can be occupied by any of the 'L' or 'R' pieces.
 *
 * Return true if it is possible to obtain the string target by moving the pieces of the string start any
 * number of times. Otherwise, return false.
 *
 * Example 1:
 *
 * Input: start = "_L__R__R_", target = "L______RR"
 * Output: true
 * Explanation: We can obtain the string target from start by doing the following moves:
 * - Move the first piece one step to the left, start becomes equal to "L___R__R_".
 * - Move the last piece one step to the right, start becomes equal to "L___R___R".
 * - Move the second piece three steps to the right, start becomes equal to "L______RR".
 * Since it is possible to get the string target from start, we return true.
 *
 * Example 2:
 *
 * Input: start = "R_L_", target = "__LR"
 * Output: false
 * Explanation: The 'R' piece in the string start can move one step to the right to obtain "_RL_".
 * After that, no pieces can move anymore, so it is impossible to obtain the string target from start.
 *
 * Example 3:
 *
 * Input: start = "_R", target = "R_"
 * Output: false
 * Explanation: The piece in the string start can move only to the right, so it is impossible to obtain the
 * string target from start.
 *
 * Constraints:
 *
 * - n == start.length == target.length
 *
 * - 1 <= n <= 10^5
 *
 * - start and target consist of the characters 'L', 'R', and '_'.
 */
public class Solution2337_MovePiecesToObtainAString_Approach1 {

    public boolean canChange(String start, String target) {
        // To keep track of visited states to avoid cycles
        Set<String> visitedStates = new HashSet<>();
        // Queue for current state
        Queue<String> stateQueue = new LinkedList<>();
        // Start with the initial state
        stateQueue.add(start);

        while (!stateQueue.isEmpty()) {
            String currentState = stateQueue.poll();

            // If we reach the target state, return true
            if (currentState.equals(target)) return true;

            for (
                int position = 1;
                position < currentState.length();
                position++
            ) {
                // Try moving 'L' to the left
                if (
                    currentState.charAt(position) == 'L' &&
                    currentState.charAt(position - 1) == '_'
                ) {
                    char[] stateArray = currentState.toCharArray();
                    swap(stateArray, position, position - 1);
                    String newState = new String(stateArray);
                    if (!visitedStates.contains(newState)) {
                        // Add the new state to the queue
                        stateQueue.add(newState);
                        // Mark the new state as visited
                        visitedStates.add(newState);
                    }
                    // Restore the state
                    swap(stateArray, position, position - 1);
                }
                // Try moving 'R' to the right
                if (
                    currentState.charAt(position - 1) == 'R' &&
                    currentState.charAt(position) == '_'
                ) {
                    char[] stateArray = currentState.toCharArray();
                    swap(stateArray, position, position - 1);
                    String newState = new String(stateArray);
                    if (!visitedStates.contains(newState)) {
                        // Add the new state to the queue
                        stateQueue.add(newState);
                        // Mark the new state as visited
                        visitedStates.add(newState);
                    }
                    // Restore the state
                    swap(stateArray, position, position - 1);
                }
            }
        }

        // If no valid transformation sequence is found, return false
        return false;
    }

    private void swap(char[] array, int i, int j) {
        char temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }
}
