<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #494 — Target Sum

### *Dynamic Programming · Array, Dynamic Programming, Backtracking, Knapsack Problem, 0-1 Knapsack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#494** | 🟡 Medium | Array, Dynamic Programming, Backtracking, Knapsack Problem, 0-1 Knapsack | [`Solution0494_TargetSum_Approach1.java`](./Solution0494_TargetSum_Approach1.java) · [`Solution0494_TargetSum_Approach2.java`](./Solution0494_TargetSum_Approach2.java) · [`Solution0494_TargetSum_Approach3.java`](./Solution0494_TargetSum_Approach3.java) | [Open Problem](https://leetcode.com/problems/target-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and an integer `target`.

You want to build an **expression** out of nums by adding one of the symbols `'+'` and `'-'` before each integer in nums and then concatenate all the integers.

  * For example, if `nums = [2, 1]`, you can add a `'+'` before `2` and a `'-'` before `1` and concatenate them to build the expression `"+2-1"`.



Return the number of different **expressions** that you can build, which evaluates to `target`.

**Example 1:**
    
    
    **Input:** nums = [1,1,1,1,1], target = 3
    **Output:** 5
    **Explanation:** There are 5 ways to assign symbols to make the sum of nums be target 3.
    -1 + 1 + 1 + 1 + 1 = 3
    +1 - 1 + 1 + 1 + 1 = 3
    +1 + 1 - 1 + 1 + 1 = 3
    +1 + 1 + 1 - 1 + 1 = 3
    +1 + 1 + 1 + 1 - 1 = 3
    

**Example 2:**
    
    
    **Input:** nums = [1], target = 1
    **Output:** 1
    

**Constraints:**

  * `1 <= nums.length <= 20`
  * `0 <= nums[i] <= 1000`
  * `0 <= sum(nums[i]) <= 1000`
  * `-1000 <= target <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0494_TargetSum_Approach1.java`](./Solution0494_TargetSum_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Try addition and subtraction.

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

For each number, we have two choice.

- Add the number
- Subtract the number

But problem is that we don't know we should add or subtract the number. That's why we try both for each number one by one.

We have to keep current result, so this is Dynamic Programming.

This is base case. Let's see one by one.

We found `1` at index `0`, so we can create `1` and `-1`.

That means we can create one `total 1` and one `total -1`. We use `counter` for the next number.

We try the both case. Now we have one `total 1` and one `total -1`, so

`counter` should be

With two `1`(index `0` and index `1`). We can create one `total 2`, two `total 0` and one `total -2`.

Next we found `1` at index 2.

`counter` should be

Now I hope you understand concept of my algorithm. Let me skip the explanation.

After that we have `counter` like...

Target is `3`.

---

---

**Complexity**

Base on Python. Other languages might be different.

- Time complexity: $$O(n * t)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(t)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**Step 1: Initialize a Counter HashMap**

- **Purpose:** This dictionary stores the possible sums and their corresponding counts (i.e., the number of ways to achieve that sum).
- **Initial state:** `{0: 1}` → There is **one way** to achieve the sum `0`, which is by doing nothing at the beginning.

---

**Step 2: Iterate Over Each Number in `nums`**

- **Purpose:** Process each number `n` in `nums` and update the possible sums.

---

**Step 3: Create a Temporary Hash Map for New Sums**

- **Purpose:** A temporary dictionary `temp` will store the new possible sums and their counts as we update the state.

---

**Step 4: Iterate Over the Existing Sums in `counter`**

- **Purpose:** Loop through all previously stored sums (`total`) and their occurrence counts (`count`).

---

**Step 5: Compute New Possible Sums**

- **Purpose:** For each `total` in `counter`, compute two new sums:
  - **Adding `n`** to `total` → `total + n`
  - **Subtracting `n`** from `total` → `total - n`
- **Updating the count:**
  - If `total + n` or `total - n` is already in `temp`, increase its count by `count`.
  - Otherwise, initialize it with `count`.

---

**Step 6: Update `counter`**

- **Purpose:** Replace `counter` with `temp`, so that the next iteration considers only the new sums.

---

**Step 7: Return the Count for the Target Sum**

- **Purpose:** Return the number of ways to form `target` from `counter`. If `target` is not found, return `0`.

---

Thank you for reading my post.

⭐️ Sum series video

_Explanation source: [original post](https://leetcode.com/problems/target-sum/solutions/6847378/)_

```java
import java.util.*;

public class Solution0494_TargetSum_Approach1 {

    // Tracks the total number of ways to reach the target
    int totalWays = 0;

    public int findTargetSumWays(int[] nums, int target) {
        calculateWays(nums, 0, 0, target);
        return totalWays;
    }

    private void calculateWays(
        int[] nums,
        int currentIndex,
        int currentSum,
        int target
    ) {
        if (currentIndex == nums.length) {
            // Check if the current sum matches the target
            if (currentSum == target) {
                totalWays++;
            }
        } else {
            // Include the current number with a positive sign
            calculateWays(
                nums,
                currentIndex + 1,
                currentSum + nums[currentIndex],
                target
            );
            // Include the current number with a negative sign
            calculateWays(
                nums,
                currentIndex + 1,
                currentSum - nums[currentIndex],
                target
            );
        }
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0494_TargetSum_Approach2.java`](./Solution0494_TargetSum_Approach2.java)

```java
import java.util.*;

public class Solution0494_TargetSum_Approach2 {

    // Sum of all elements in the array
    int totalSum;

    public int findTargetSumWays(int[] nums, int target) {
        totalSum = Arrays.stream(nums).sum();

        int[][] memo = new int[nums.length][2 * totalSum + 1];
        for (int[] row : memo) {
            Arrays.fill(row, Integer.MIN_VALUE);
        }
        return calculateWays(nums, 0, 0, target, memo);
    }

    private int calculateWays(
        int[] nums,
        int currentIndex,
        int currentSum,
        int target,
        int[][] memo
    ) {
        if (currentIndex == nums.length) {
            // Check if the current sum matches the target
            if (currentSum == target) {
                return 1;
            } else {
                return 0;
            }
        } else {
            // Check if the result is already computed
            if (
                memo[currentIndex][currentSum + totalSum] != Integer.MIN_VALUE
            ) {
                return memo[currentIndex][currentSum + totalSum];
            }
            // Calculate ways by adding the current number
            int add = calculateWays(
                nums,
                currentIndex + 1,
                currentSum + nums[currentIndex],
                target,
                memo
            );

            // Calculate ways by subtracting the current number
            int subtract = calculateWays(
                nums,
                currentIndex + 1,
                currentSum - nums[currentIndex],
                target,
                memo
            );

            // Store the result in memoization table
            memo[currentIndex][currentSum + totalSum] = add + subtract;

            return memo[currentIndex][currentSum + totalSum];
        }
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0494_TargetSum_Approach3.java`](./Solution0494_TargetSum_Approach3.java)

```java
import java.util.*;

public class Solution0494_TargetSum_Approach3 {

    public int findTargetSumWays(int[] nums, int target) {
        int totalSum = Arrays.stream(nums).sum();
        int[][] dp = new int[nums.length][2 * totalSum + 1];

        // Initialize the first row of the DP table
        dp[0][nums[0] + totalSum] = 1;
        dp[0][-nums[0] + totalSum] += 1;

        // Fill the DP table
        for (int index = 1; index < nums.length; index++) {
            for (int sum = -totalSum; sum <= totalSum; sum++) {
                if (dp[index - 1][sum + totalSum] > 0) {
                    dp[index][sum + nums[index] + totalSum] += dp[index -
                        1][sum + totalSum];
                    dp[index][sum - nums[index] + totalSum] += dp[index -
                        1][sum + totalSum];
                }
            }
        }

        // Return the result if the target is within the valid range
        return Math.abs(target) > totalSum
            ? 0
            : dp[nums.length - 1][target + totalSum];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0494_TargetSum_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0494_target_sum/java/Solution0494_TargetSum_Approach1Test.java)
- [`Solution0494_TargetSum_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0494_target_sum/java/Solution0494_TargetSum_Approach2Test.java)
- [`Solution0494_TargetSum_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0494_target_sum/java/Solution0494_TargetSum_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
