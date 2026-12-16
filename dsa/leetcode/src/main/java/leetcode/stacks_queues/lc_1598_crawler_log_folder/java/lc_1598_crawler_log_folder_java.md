<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #1598 — Crawler Log Folder

### *Stacks & Queues · Array, String, Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1598** | 🟢 Easy | Array, String, Stack | [`Solution1598_CrawlerLogFolder_Approach1.java`](./Solution1598_CrawlerLogFolder_Approach1.java) · [`Solution1598_CrawlerLogFolder_Approach2.java`](./Solution1598_CrawlerLogFolder_Approach2.java) | [Open Problem](https://leetcode.com/problems/crawler-log-folder/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The Leetcode file system keeps a log each time some user performs a _change folder_ operation.

The operations are described below:

  * `"../"` : Move to the parent folder of the current folder. (If you are already in the main folder, **remain in the same folder**).
  * `"./"` : Remain in the same folder.
  * `"x/"` : Move to the child folder named `x` (This folder is **guaranteed to always exist**).



You are given a list of strings `logs` where `logs[i]` is the operation performed by the user at the `i^th` step.

The file system starts in the main folder, then the operations in `logs` are performed.

Return _the minimum number of operations needed to go back to the main folder after the change folder operations._

**Example 1:**

![](./images/lc_1598_crawler_log_folder_img1.png)
    
    
    **Input:** logs = ["d1/","d2/","../","d21/","./"]
    **Output:** 2
    **Explanation:** Use this change folder operation "../" 2 times and go back to the main folder.
    

**Example 2:**

![](./images/lc_1598_crawler_log_folder_img2.png)
    
    
    **Input:** logs = ["d1/","d2/","./","d3/","../","d31/"]
    **Output:** 3
    

**Example 3:**
    
    
    **Input:** logs = ["d1/","../","../","../"]
    **Output:** 0
    

**Constraints:**

  * `1 <= logs.length <= 10^3`
  * `2 <= logs[i].length <= 10`
  * `logs[i]` contains lowercase English letters, digits, `'.'`, and `'/'`.
  * `logs[i]` follows the format described in the statement.
  * Folder names consist of lowercase English letters and digits.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1598_CrawlerLogFolder_Approach1.java`](./Solution1598_CrawlerLogFolder_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

<blockquote>
        <p>
            <b>
                Just don\'t give up trying to do what you really want to do. Where there is love and inspiration, I don\'t think you can go wrong.
            </b>
        </p>
        <p>
            --- Ella Fitzgerald ---
        </p>
</blockquote>

**\uD83D\uDC51Problem Explanation and Understanding**

**\uD83C\uDFAF Problem Description**

You are given a list of strings `logs` where:
    1. `../` represents go to the parent folder if it exists
    2. `./` represents stay in this folder (just trash, forget about this)
    3. `x/` represents go to child directory `x` which is always exists
You want to perform every of this logs and return minimum (actually, doesn\'t matter, just don\'t go back and forth) number of steps to return to main (start) folder.

**\uD83D\uDCE5\u2935\uFE0F Input**

- String array `logs`

**\uD83D\uDCE4\u2934\uFE0F Output**

Number of steps to return to main folder

---

**1\uFE0F\u20E3\u2728 Approach 1: Real Simulation With Path Saving**

**\uD83E\uDD14 Intuition**

There\'s no need in this approach if you solve specifically this problem, but what if you were asked to return actual path where user stopped?
- We start in main folder, so initially our path stack is empty. We want to use stack because as soon as we find `../` we want to pop the last path we added to this stack
- We iterate through logs and every time we face `../` we pop last element from stack (only if it\'s not empty, which tell us that we are already in main)
- Every time we face not `../` and not `./` we add log to the stack as new path element.
- At the end we want to return len of the stack because it\'s number of steps we need to return to main (pop every element from path with `../`)

**\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB Coding**

- Initialize an empty list `paths_stack` to keep track of the current directory path.
- Iterate through each log entry in the `logs` list:
    - If the log is `../`, check if `paths_stack` is not empty and pop last element
    - If the log isn\'t `../` or `./` then add new path element to `paths_stack`
- Return length of the `path_stack` after perfoming all operations

**\uD83D\uDCD2 Complexity Analysis**

- \u23F0 Time complexity: O(n), since we iterate through whole array `logs`
- \uD83E\uDDFA Space complexity: O(n), since we use `paths_stack` which can be of size `n` in worst case

**\uD83D\uDCBB Code**

**2\uFE0F\u20E3\uD83D\uDE0E Approach 2: Depth Counting**

**\uD83E\uDD14 Intuition**

So, as was said there\'s no need to save path in original problem, all you need - count how far from main you are now.
- If you find any path element except `../` and `./` then you know for sure that you go in next directory and increased your "distance" from main on 1 (you need now one for step to return to main, because now you need to return to parent of this directory first)
- If you find `../` and you are now not in main (so distance counter is bigger than 0) you know that this will reduce number of steps to return to main on 1, because initially you would go to the parent of this directory but now you was moved there with log and so you don\'t need to do this additional step.

**\uD83D\uDC69\uD83C\uDFFB\u200D\uD83D\uDCBB Coding**

- Initialize counter `res` to keep track of the current depth.
- Iterate through each log entry in the `logs` list:
    - If the log is `../`, check if `res` is not zero and subtract 1 from it
    - If the log isn\'t `../` or `./` then add 1 do `res` since we found new path element.
- Return `res` which represents current depth

**\uD83D\uDCD7 Complexity Analysis**

- \u23F0 Time complexity: O(n), since we iterate through whole array `logs`
- \uD83E\uDDFA Space complexity: O(1), since no extra space is used

**\uD83D\uDCBB Code**

**\uD83D\uDCA1\uD83D\uDCA1\uD83D\uDCA1I encourage you to check out [my profile](https://leetcode.com/heir-of-god/) and [Project-S](https://github.com/Heir-of-God/Project-S) project for detailed explanations and code for different problems (not only Leetcode). Happy coding and learning!\uD83D\uDCDA**

**Please consider *upvote*\u2B06\uFE0F\u2B06\uFE0F\u2B06\uFE0F because I try really hard not just to put here my code and rewrite testcase to show that it works but explain you WHY it works and HOW. Thank you\u2764\uFE0F**

**If you have any doubts or questions feel free to ask them in comments. I will be glad to help you with understanding\u2764\uFE0F\u2764\uFE0F\u2764\uFE0F**

_Explanation source: [original post](https://leetcode.com/problems/crawler-log-folder/solutions/5451537/)_

```java
import java.util.*;

public class Solution1598_CrawlerLogFolder_Approach1 {

    public int minOperations(String[] logs) {
        int folderDepth = 0;

        // Iterate through each log operation
        for (String currentOperation : logs) {
            // Go up one directory if "../" is encountered, but don't go above the root
            if (currentOperation.equals("../")) {
                folderDepth = Math.max(0, folderDepth - 1);
            }
            // Increase depth if the log is not 'stay in the current directory'
            else if (!currentOperation.equals("./")) {
                // Go down one directory
                folderDepth++;
            }
            // Ignore "./" operations as they don't change the current folder
        }

        return folderDepth;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1598_CrawlerLogFolder_Approach2.java`](./Solution1598_CrawlerLogFolder_Approach2.java)

```java
import java.util.*;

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
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1598_CrawlerLogFolder_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1598_crawler_log_folder/java/Solution1598_CrawlerLogFolder_Approach1Test.java)
- [`Solution1598_CrawlerLogFolder_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_1598_crawler_log_folder/java/Solution1598_CrawlerLogFolder_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
