package leetcode.heaps.lc_0621_task_scheduler.java;

// Problem: Task Scheduler
// Approach 2/3: Official Editorial #2
// Source: https://leetcode.com/problems/task-scheduler/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #621 - Task Scheduler (Medium)
 *
 * You are given an array of CPU tasks, each labeled with a letter from A to Z, and a number n. Each CPU
 * interval can be idle or allow the completion of one task. Tasks can be completed in any order, but
 * there's a constraint: there has to be a gap of at least n intervals between two tasks with the same
 * label.
 *
 * Return the minimum number of CPU intervals required to complete all tasks.
 *
 * Example 1:
 *
 * Input: tasks = ["A","A","A","B","B","B"], n = 2
 *
 * Output: 8
 *
 * Explanation: A possible sequence is: A -> B -> idle -> A -> B -> idle -> A -> B.
 *
 * After completing task A, you must wait two intervals before doing A again. The same applies to task B. In
 * the 3^rd interval, neither A nor B can be done, so you idle. By the 4^th interval, you can do A again as
 * 2 intervals have passed.
 *
 * Example 2:
 *
 * Input: tasks = ["A","C","A","B","D","B"], n = 1
 *
 * Output: 6
 *
 * Explanation: A possible sequence is: A -> B -> C -> D -> A -> B.
 *
 * With a cooling interval of 1, you can repeat a task after just one other task.
 *
 * Example 3:
 *
 * Input: tasks = ["A","A","A", "B","B","B"], n = 3
 *
 * Output: 10
 *
 * Explanation: A possible sequence is: A -> B -> idle -> idle -> A -> B -> idle -> idle -> A -> B.
 *
 * There are only two types of tasks, A and B, which need to be separated by 3 intervals. This leads to
 * idling twice between repetitions of these tasks.
 *
 * Constraints:
 *
 * - 1 <= tasks.length <= 10^4
 *
 * - tasks[i] is an uppercase English letter.
 *
 * - 0 <= n <= 100
 */
public class Solution0621_TaskScheduler_Approach2 {
    public int leastInterval(char[] tasks, int n) {
        // Create a frequency array to keep track of the count of each task
        int[] freq = new int[26];
        for (char task : tasks) {
            freq[task - 'A']++;
        }

        // Sort the frequency array in non-decreasing order
        Arrays.sort(freq);
        // Calculate the maximum frequency of any task
        int maxFreq = freq[25] - 1;
        // Calculate the number of idle slots that will be required
        int idleSlots = maxFreq * n;

        // Iterate over the frequency array from the second highest frequency to the lowest frequency
        for (int i = 24; i >= 0 && freq[i] > 0; i--) {
            // Subtract the minimum of the maximum frequency and the current frequency from the idle slots
            idleSlots -= Math.min(maxFreq, freq[i]);
        }

        // If there are any idle slots left, add them to the total number of tasks
        return idleSlots > 0 ? idleSlots + tasks.length : tasks.length;
    }
}
