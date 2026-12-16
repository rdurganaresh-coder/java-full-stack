<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #3177 — Find the Maximum Length of a Good Subsequence II

### *Dynamic Programming · Array, Hash Table, Dynamic Programming*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3177** | 🔴 Hard | Array, Hash Table, Dynamic Programming | [`Solution3177_FindTheMaximumLengthOfAGoodSubsequenceIi.java`](./Solution3177_FindTheMaximumLengthOfAGoodSubsequenceIi.java) | [Open Problem](https://leetcode.com/problems/find-the-maximum-length-of-a-good-subsequence-ii/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and a **non-negative** integer `k`. A sequence of integers `seq` is called **good** if there are **at most** `k` indices `i` in the range `[0, seq.length - 2]` such that `seq[i] != seq[i + 1]`.

Return the **maximum** possible length of a **good** subsequence of `nums`.

**Example 1:**

**Input:** nums = [1,2,1,1,3], k = 2

**Output:** 4

**Explanation:**

The maximum length subsequence is `[_1_ ,_2_ ,_1_ ,_1_ ,3]`.

**Example 2:**

**Input:** nums = [1,2,3,4,5,1], k = 0

**Output:** 2

**Explanation:**

The maximum length subsequence is `[_1_ ,2,3,4,5,_1_]`.

**Constraints:**

  * `1 <= nums.length <= 5 * 10^3`
  * `1 <= nums[i] <= 10^9`
  * `0 <= k <= min(50, nums.length)`

---

## ☕ Java Solutions

### 💡 Approach 1: Easy Transition from O(n*n*k) to O(n*k) — [`Solution3177_FindTheMaximumLengthOfAGoodSubsequenceIi.java`](./Solution3177_FindTheMaximumLengthOfAGoodSubsequenceIi.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
The problem requires us to find the maximum length of a subsequence where we can have at most k unequal adjacent pairs. This means that while building the subsequence, we need to track how many times we transition from one number to a different one.

A dynamic programming (DP) approach works well for this problem because:

We need to store results for subproblems (previous subsequences) to efficiently build longer subsequences.
At each step, we have two main choices:
Continue an existing sequence where the current number has appeared before.
Start a new sequence with a different number, increasing the unequal pair count.
By using a DP table along with hash maps, we can efficiently keep track of previous occurrences and optimize our subsequence construction.

**Approach**

<!-- Describe your approach to solving the problem. -->
**1. Define DP State**

Let dp[i][p] represent the maximum length of a subsequence ending at index i with exactly p unequal pairs.

Base Case: A single element is a valid subsequence with 0 unequal pairs → dp[i][0] = 1
We maintain a hash map (lastSeen) to track the last occurrence of each number.
**2. Transition Cases**

We iterate over the array and update dp[i][p] based on two cases:

**Case 1**: Append nums[i] to a previous occurrence of the same number
If nums[i] appeared earlier at index lastIndex, we extend the subsequence without adding a new unequal pair.

Transition:
𝑑𝑝[𝑖][𝑝] = max⁡(𝑑𝑝[𝑖][𝑝], 𝑑𝑝[𝑙𝑎𝑠𝑡𝐼𝑛𝑑𝑒𝑥][𝑝] + 1)
dp[i][p] = max(dp[i][p], dp[lastIndex][p] + 1)

This ensures that we extend subsequences efficiently without increasing the count of unequal pairs.

**Case 2**: Append nums[i] to a different previous number, increasing unequal pairs
Instead of extending the same-number sequence, we take the best sequence so far with p unequal pairs and extend it with nums[i], adding an unequal pair.
Transition:
𝑑𝑝[𝑖][𝑝+1] = max(𝑑𝑝[𝑖][𝑝+1], maxLengthWith_X_UnequalPairs[𝑝] + 1)
dp[i][p+1] = max(dp[i][p+1],maxLengthWith_X_UnequalPairs[p]+1)
Here, maxLengthWith_X_UnequalPairs[p] tracks the longest sequence found so far with p unequal pairs.
**3. Track Global Maximum**

Maintain an array maxLengthWith_X_UnequalPairs[p] to store the best subsequence length for each p value.
Update maxLengthWith_X_UnequalPairs[p] dynamically after each iteration.
Finally, return the maximum value found in maxLengthWith_X_UnequalPairs.

**Complexity**

- Time complexity: O(n*k)
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: O(n*k)
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/find-the-maximum-length-of-a-good-subsequence-ii/solutions/6525000/)_

```java
import java.util.*;

public class Solution3177_FindTheMaximumLengthOfAGoodSubsequenceIi {
    public int maximumLength(int[] nums, int k) {
        int n = nums.length;

        /*
        dp[x][y] -> tracks number of good subsequence ending at index 'x' with 
                    'y' unequal pairs
        */
        int[][] dp = new int[n][k + 1];

        /* keeps track of last occurence of each element ans is also used to check if 
        an element was already considered previously */
        HashMap<Integer, Integer> lastOccurence = new HashMap<>();

        //keeps track of maxlength achieved when there were 'x' unequal pairs
        int[] maxLengthWith_X_UnequalPairs = new int[k + 1];


        // Base case: the first number itself is a subsequence with zero unequal pairs
        dp[0][0] = 1;

        lastOccurence.put(nums[0], 0);

        maxLengthWith_X_UnequalPairs[0] = 1;
         
        /*  
        We will consider 2 cases for each dp state:
            1) If element has already occured, then we add the curr element to the seq
               where the lastOccurence (variable lastOcc and map are used for this) of 
               the currElem as occured.
            2)  Now, the second case is we add this number to any sequence where p < k
                and then update p + 1 with the longest sequence(procedure written in
                the loop
        */
        for (int i = 1; i < n; i++) {
            int val = nums[i];
            dp[i][0] = 1;

            /* This variable is used to track maxPossible changes possible till 'i'th 
             element.*/
            int maxPossibleP = Math.min(i, k);

            /* 
                case1: If number is found in map then
                add the number to sequence of the last occurence of that number
                We need to do this for all the sequences from 0 -> maxPossibleP
            */
            if (lastOccurence.containsKey(val)) {
                int lastOcc = lastOccurence.get(val);

                for (int p = 0; p <= maxPossibleP; p++) {
                    dp[i][p] = Math.max(dp[i][p], dp[lastOcc][p] + 1);
                }
            }
            lastOccurence.put(nums[i], i);


            // 2. Append this number to a previous different number
            for (int p = 0; p < maxPossibleP; p++) {
                /*
                Case 2:
                So now we add our curr element to a sequence where 
                the previous element was different, thereby increasing 
                the count of unequal pairs (p + 1). This means we take 
                the best length achieved so far with 'p' unequal pairs 
                and extend it by adding this new element.
                */
                dp[i][p + 1] = Math.max(dp[i][p + 1], maxLengthWith_X_UnequalPairs[p] + 1);
            }

            //update out maxLengthWith_X_UnequalPairs array every time
            for (int p = 0; p <= maxPossibleP; p++) {
                maxLengthWith_X_UnequalPairs[p] = Math.max(maxLengthWith_X_UnequalPairs[p], dp[i][p]);
            }
        }
        int ans = 0;
        for (int i = 0; i <= k; i++) {
            ans = Math.max(ans, maxLengthWith_X_UnequalPairs[i]);
        }
        return ans;

    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3177_FindTheMaximumLengthOfAGoodSubsequenceIiTest.java`](../../../../../../test/java/leetcode/dp/lc_3177_find_the_maximum_length_of_a_good_subsequence_ii/java/Solution3177_FindTheMaximumLengthOfAGoodSubsequenceIiTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
