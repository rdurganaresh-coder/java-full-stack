<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #416 — Partition Equal Subset Sum

### *Dynamic Programming · Array, Dynamic Programming, Knapsack Problem, 0-1 Knapsack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#416** | 🟡 Medium | Array, Dynamic Programming, Knapsack Problem, 0-1 Knapsack | [`Solution0416_PartitionEqualSubsetSum_Approach1.java`](./Solution0416_PartitionEqualSubsetSum_Approach1.java) · [`Solution0416_PartitionEqualSubsetSum_Approach2.java`](./Solution0416_PartitionEqualSubsetSum_Approach2.java) · [`Solution0416_PartitionEqualSubsetSum_Approach3.java`](./Solution0416_PartitionEqualSubsetSum_Approach3.java) | [Open Problem](https://leetcode.com/problems/partition-equal-subset-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums`, return `true` _if you can partition the array into two subsets such that the sum of the elements in both subsets is equal or_`false` _otherwise_.

**Example 1:**
    
    
    **Input:** nums = [1,5,11,5]
    **Output:** true
    **Explanation:** The array can be partitioned as [1, 5, 5] and [11].
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,5]
    **Output:** false
    **Explanation:** The array cannot be partitioned into equal sum subsets.
    

**Constraints:**

  * `1 <= nums.length <= 200`
  * `1 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: 0/1 Knapsack DP |✅With Images |🚶‍♂️Example Walkthrough | C++ | Python | Java — [`Solution0416_PartitionEqualSubsetSum_Approach1.java`](./Solution0416_PartitionEqualSubsetSum_Approach1.java)

#### 📝 Explanation

**🤔 Understanding the Question**

- We're given an array `nums` and we need to find whether we can split it into **two subsets with equal sum**.

---
**💡 Approach**

**1️⃣ Step 1 →**

- When the sum of the array is **odd**, then **splitting it into subsets with equal sum is not possible**.
- **For example →** `[1, 3, 5]`
    - As the sum here (1 + 3 + 5 = `9`) is **odd**, therefore any partition into subsets can not divide it.
- So **First Case** → if `sum % 2 != 0` then `return false`.

**2️⃣ Step 2 →**

- Our `targetSum` here is basically `(total sum) / 2` because if one subset of the array adds up to the total sum, the **rest of the remaining elements** will accumulate the other half of total sum.
-  So **Second Case** → `targetSum` = `totalSum / 2`.

**3️⃣ Step 3 →**

- Initialize a boolean `dp` array of size `targetSum + 1`, where `dp[i]` stores,
    - **True** if having sum `i` by the subset is possible.
    - **False** if having sum `i` by the subset is not possible.
- `dp[0]` is initially **true** as having sum `0` is obviously **true** (not picking any elements).
- This helps us track **what subset sums can be reached** using the **available numbers**.

**4️⃣ Step 4 →**

- Iterate over the array and keep updating `dp[i]` based on the observation whether getting subset sum `i` is possible or not **including that number**.
- Here we use **DP knapsack logic** as we have to think at every index whether we can make sum `i` by including or excluding that number, that is, a **0/1 decision**.

**5️⃣ Step 5 →**

- We iterate from the `targetSum` down to the current number `num` to ensure that **each number is only used once** during the update process. This reverse iteration **prevents the same number from being counted multiple times** within the same loop.
- To make this simpler we keep marking `dp[currSum]` as **true** if its included.
- We also keep checking within this loop that if at any point we reach `dp[11]` = **true** then we return **true** as this subset sum is possible.

---
**🚶‍♂️ Example Walkthrough**

- **For example →** For the array in the Given **Test Case 1**,
    - `nums = [1, 5, 11, 5]` this is how our approach looks step-wise.
**1️⃣ Step 1 →**

- Find the **sum of the array** and check whether the **sum is odd**.

**2️⃣ Step 2 →**

- Find the `targetSum` we want to attain for **partitioning the array into equal subsets**.

**3️⃣ Step 3 →**

- Initialize a `dp` array of size `targetSum + 1` with all indexes marked as **false** initially except `0` where `dp[i]` represents whether subset sum `i` is possible or not.

**4️⃣&5️⃣ Step 4 & 5 →**

- Traverse over the array and check for possible subset sums from `targetSum to num`.

- Now we check as `dp[targetSum]` / `dp[11]` = **true**, therefore we return **true**.
- Here is the above testcase dry run in tabular format,
* For   `nums = [1, 5, 11, 5]`,
- **Target Sum →** `11`
- **Initial DP →** `[T, F, F, F, F, F, F, F, F, F, F, F]`

| Step              | num | currSum Range   | Updated dp[i]                                |
|-------------------|-----|------------------|-----------------------------------------------|
| Initial           | -   | -                | [T, F, F, F, F, F, F, F, F, F, F, F]          |
| Process num = 1   | 1   | 11 → 1           | dp[1] = dp[1] || dp[0] → T                    |
| After num = 1     |     |                  | [T, T, F, F, F, F, F, F, F, F, F, F]          |
| Process num = 5   | 5   | 11 → 5           | dp[5] = dp[5] || dp[0] → T                    |
|                   |     |                  | dp[6] = dp[6] || dp[1] → T                    |
| After num = 5     |     |                  | [T, T, F, F, F, T, T, F, F, F, F, F]          |
| Process num = 11  | 11  | 11               | dp[11] = dp[11] || dp[0] → T                  |
| After num = 11    |     |                  | [T, T, F, F, F, T, T, F, F, F, F, T]          |
| Process num = 5   | 5   | 11 → 5           | dp[10] = dp[10] || dp[5] → T                  |
|                   |     |                  | dp[9] = dp[9] || dp[4] → F                    |
|                   |     |                  | dp[8] = dp[8] || dp[3] → F                    |
|                   |     |                  | dp[7] = dp[7] || dp[2] → F                    |
|                   |     |                  | dp[6] = dp[6] || dp[1] → T (already T)        |
| After num = 5     |     |                  | [T, T, F, F, F, T, T, F, F, F, T, T]          |

- **Final dp[11] = True → Partition Possible ✅**
- **Time Complexity →** $$O(n\ * \ targetSum)$$
    - `n` is the number of elements in `nums`.
- **Space Complexity →** $$O(targetSum)$$.

---
**💻 Implementation**

_Explanation source: [original post](https://leetcode.com/problems/partition-equal-subset-sum/solutions/6623686/)_

```java
import java.util.*;

public class Solution0416_PartitionEqualSubsetSum_Approach1 {
    public boolean canPartition(int[] nums) {
        int totalSum = 0;
        for (int num : nums) totalSum += num;
        if (totalSum % 2 != 0) return false;
        int targetSum = totalSum / 2;
        boolean[] dp = new boolean[targetSum + 1];
        dp[0] = true;
        for (int num : nums) {
            for (int currSum = targetSum; currSum >= num; currSum--) {
                dp[currSum] = dp[currSum] || dp[currSum - num];
                if (dp[targetSum]) return true;
            }
        }
        return dp[targetSum];
    }
}
```

### 💡 Approach 2: 【Video】Detailed explanation with dynamic programming — [`Solution0416_PartitionEqualSubsetSum_Approach2.java`](./Solution0416_PartitionEqualSubsetSum_Approach2.java)

#### 📝 Explanation

**Intuition**

Using Dynamic Programming

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

First of all

---

Quetion?

How can we know total number of two subsets?

---

Simply, we will divide total of the input array by `2`.

If `(1 + 5 + 11 + 5)` is `odd number`, we should return `false` immediately, because we can't create two same totals.

In this case, if we create `11`, there is possibility that we can create two same total of subsets because we know that total of the input arary is `22`.

In this case, we have `11` at index `2`.

The difficulty of this question is that this is not subarray, so we can use any numbers such as `[1,5,5]` from `[1,5,11,5]`.

That's why we need to keep result of numbers we created so far.

For example, let's think about a simple example`[1,5]`.

At index `0`, we can create only `1` but at index `2`, we can create `5` and `6` because at index `0`, we created `1`, so `6` should be `1 + 5`.

Since we can create various totals with new numbers, dynamic programming is appropriate to keep track of those totals.

**What should we keep with dynamic programming?**

Simply, whether we can create each number. If we can create that number, we should have `true`.

Our goal is to find `11`(= index `11`), that's why if index `11` is `true`, we can return `true`.

Next

Are you sure? Yes, I'm sure.

That's because we have `true` at index `0` and index `1`, **that means we can create numbers with `0 + 5` and `1 + 5` which are total `5` and total `6`.** So next time we can create numbers like

Next, we find `11`.

`12`, `16` and `17` are out of bounds which means more than half of total, so we don't have care about the numbers.

And we found total `11`.

As you know, we can create `[11]` and `[1,5,5]`.

total of all numbers is `22` and we created `11` with only index `2`. That's why we can say the sum of the remaining numbers is definitely `11`.

Looks good!

---

**Complexity**

Based on Python. Other languages might be different.

- Time complexity: $$O(n * m)$$
`m` is length of `dp`

- Space complexity: $$O(m)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**Step 1: Compute the Total Sum**

- First, calculate the **total sum** of all elements in `nums`.

---

**Step 2: Check If the Sum Is Odd**

- If the total sum is **odd**, it's **impossible** to split it into two equal subsets, so return `False` immediately.

---

**Step 3: Define the Target Sum**

- Since we need two **equal** subsets, we set `target = total / 2`.
- Now, the problem reduces to **finding a subset whose sum is exactly `target`**.

---

**Step 4: Initialize the DP Array**

- **`dp[i]`** represents **whether it is possible to get a subset sum of `i`**.
- Initially, `dp[0] = True`, since a subset sum of `0` is always possible (by picking no elements).
- Other values are initialized to `False`.

---

**Step 5: Iterate Through the Numbers**

- Iterate over each number `n` in `nums` and update the `dp` array accordingly.

---

**Step 6: Update the DP Array from Right to Left**

- We iterate **backward** from `target` to `n`.
- **Why backward?**
  - If we update `dp[i]` from left to right, we might **reuse the same number multiple times** within the same iteration.
  - By iterating **backward**, we ensure each number is used only once in this step.

---

**Step 7: Check If We Can Form `i` Using `n`**

- If `dp[i]` is already `True`, we skip it (`continue`).
- Otherwise, if `dp[i - n]` was `True`, it means we can now reach `i` by adding `n`, so we set `dp[i] = True`.

---

**Step 8: Early Exit Optimization**

- **`dp[-1]` is `dp[target]`**, meaning we have already found a subset whose sum equals `target`.
- If `dp[target] == True`, return `True` immediately to save computation.

---

**Step 9: Final Result**

- If we finish iterating through all numbers and never reach `dp[target] = True`, return `False`.

---

Thank you for reading my post.

⭐️ Similar solution video

_Explanation source: [original post](https://leetcode.com/problems/partition-equal-subset-sum/solutions/6847382/)_

```java
import java.util.*;

public class Solution0416_PartitionEqualSubsetSum_Approach2 {
    public boolean canPartition(int[] nums) {
        int total = Arrays.stream(nums).sum();
        if (total % 2 != 0) return false;

        int target = total / 2;
        boolean[] dp = new boolean[target + 1];
        dp[0] = true;

        for (int n : nums) {
            for (int i = target; i >= n; i--) {
                if (dp[i]) continue;
                if (dp[i - n]) dp[i] = true;
                if (dp[target]) return true;
            }
        }

        return false;        
    }
}
```

### 💡 Approach 3: Beats 100% 🎯 || ✨Smaller and Efficient code⚡🧠 — [`Solution0416_PartitionEqualSubsetSum_Approach3.java`](./Solution0416_PartitionEqualSubsetSum_Approach3.java)

#### 📝 Explanation

**🧠 Problem Summary**

You are given a list of positive integers. Your task is to determine whether it can be split into **two subsets** such that the **sum of elements in both subsets is equal**.

---

**💡 Key Idea**

We want to check if there's **a subset of numbers** in the array that adds up to **half of the total sum**.

- If we can find such a subset, the remaining elements will naturally form the other half.
- If the total sum is **odd**, we **cannot** split it into two equal parts — return `false`.

---

**⚙️ What’s a Bitset and Why Use It?**

A `bitset` is like an array of bits (0s and 1s), and it's very efficient for subset sum problems.

- `bit[i] == 1` means we can form a subset that adds up to sum `i`.
- `bit |= bit << num` updates all current possible subset sums by adding `num`.

---

**Approach ⚙️**

1. Compute the total sum of the array.
2. If the sum is odd, return `false` immediately as it can't be split evenly.
3. Use a `bitset` to represent which subset sums are possible. The bitset index `i` will be `true` if there's a subset with sum `i`.
4. Initialize the bitset with only the 0-th bit set (meaning sum 0 is always possible).
5. For each number in the array, update the bitset by shifting its bits to the left by the value of the number and performing a bitwise OR.
6. If `bit[sum / 2]` becomes `true` at any point, return `true` immediately — we found a valid subset.
7. If the loop finishes, return the final value of `bit[sum / 2]`.

---

**Complexity ⏱️**

- Time complexity:
  $$O(n \cdot \text{target})$$
  In practice, this bitset solution is very efficient due to hardware-level bit manipulation.

- Space complexity:
  $$O(\text{target})$$
  Because the `bitset` tracks up to `sum / 2` values.

---

**Code 💻**

**🔢 Example Walkthrough: `[1, 5, 11, 5]`**

**✏️ Step 1: Total Sum**

Target subset sum = `22 / 2 = 11`

---

**🔢 Step 2: Initialize Bitset**

---

**➕ Add 1**

---

**➕ Add 5**

---

**➕ Add 11**

---

**➕ Add 5**

---

**✅ Final Check**

✅ Therefore, `[1, 5, 11, 5]` can be split into `[11]` and `[1, 5, 5]`.

---

_Explanation source: [original post](https://leetcode.com/problems/partition-equal-subset-sum/solutions/6623879/)_

```java
import java.util.*;

public class Solution0416_PartitionEqualSubsetSum_Approach3 {
    public boolean canPartition(int[] nums) {
        int sum = 0, n = nums.length;
        
        for (int i = 0; i < n; i++)
            sum += nums[i];
        
        if (sum % 2 != 0) 
            return false;

        boolean[] dp = new boolean[10001];
        dp[0] = true;
        for (int num : nums) {
            for (int j = 10000; j >= num; j--) {
                dp[j] = dp[j] || dp[j - num];
            }
            if (dp[sum / 2]) 
                return true;
        }
        return dp[sum / 2];
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0416_PartitionEqualSubsetSum_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_0416_partition_equal_subset_sum/java/Solution0416_PartitionEqualSubsetSum_Approach1Test.java)
- [`Solution0416_PartitionEqualSubsetSum_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_0416_partition_equal_subset_sum/java/Solution0416_PartitionEqualSubsetSum_Approach2Test.java)
- [`Solution0416_PartitionEqualSubsetSum_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_0416_partition_equal_subset_sum/java/Solution0416_PartitionEqualSubsetSum_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
