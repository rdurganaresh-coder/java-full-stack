package leetcode.stacks_queues.lc_1598_crawler_log_folder.java;

// Problem: Crawler Log Folder
// Approach 2/2: Official Editorial #2
// Source: https://leetcode.com/problems/crawler-log-folder/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1598 - Crawler Log Folder (Easy)
 *
 * The Leetcode file system keeps a log each time some user performs a change folder operation.
 *
 * The operations are described below:
 *
 * - "../" : Move to the parent folder of the current folder. (If you are already in the main folder, remain
 * in the same folder).
 *
 * - "./" : Remain in the same folder.
 *
 * - "x/" : Move to the child folder named x (This folder is guaranteed to always exist).
 *
 * You are given a list of strings logs where logs[i] is the operation performed by the user at the i^th step.
 *
 * The file system starts in the main folder, then the operations in logs are performed.
 *
 * Return the minimum number of operations needed to go back to the main folder after the change folder
 * operations.
 *
 * Example 1:
 *
 * Input: logs = ["d1/","d2/","../","d21/","./"]
 * Output: 2
 * Explanation: Use this change folder operation "../" 2 times and go back to the main folder.
 *
 * Example 2:
 *
 * Input: logs = ["d1/","d2/","./","d3/","../","d31/"]
 * Output: 3
 *
 * Example 3:
 *
 * Input: logs = ["d1/","../","../","../"]
 * Output: 0
 *
 * Constraints:
 *
 * - 1 <= logs.length <= 10^3
 *
 * - 2 <= logs[i].length <= 10
 *
 * - logs[i] contains lowercase English letters, digits, '.', and '/'.
 *
 * - logs[i] follows the format described in the statement.
 *
 * - Folder names consist of lowercase English letters and digits.
 */
public class Solution1598_CrawlerLogFolder_Approach2 {

    public int minOperations(String[] logs) {
        Stack<String> folderStack = new Stack<>();

        for (String currentOperation : logs) {
            if (currentOperation.equals("../")) {
                // Move up to parent directory if not already at main folder
                if (!folderStack.empty()) {
                    folderStack.pop();
                }
            } else if (!currentOperation.equals("./")) {
                // Enter a new folder
                folderStack.push(currentOperation);
            }
            // Ignore "./" operations as they don't change the current folder
        }

        // The stack size represents the number of folders deep we are
        return folderStack.size();
    }
}
