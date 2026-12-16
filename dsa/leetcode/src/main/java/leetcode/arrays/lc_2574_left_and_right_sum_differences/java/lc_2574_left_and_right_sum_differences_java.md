<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2574 — Left and Right Sum Differences

### *Arrays, Hashing & Greedy · Array, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2574** | 🟢 Easy | Array, Prefix Sum | [`Solution2574_LeftAndRightSumDifferences_Approach1.java`](./Solution2574_LeftAndRightSumDifferences_Approach1.java) · [`Solution2574_LeftAndRightSumDifferences_Approach2.java`](./Solution2574_LeftAndRightSumDifferences_Approach2.java) · [`Solution2574_LeftAndRightSumDifferences_Approach3.java`](./Solution2574_LeftAndRightSumDifferences_Approach3.java) | [Open Problem](https://leetcode.com/problems/left-and-right-sum-differences/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` of size `n`.

Define two arrays `leftSum` and `rightSum` where:

  * `leftSum[i]` is the sum of elements to the left of the index `i` in the array `nums`. If there is no such element, `leftSum[i] = 0`.
  * `rightSum[i]` is the sum of elements to the right of the index `i` in the array `nums`. If there is no such element, `rightSum[i] = 0`.



Return an integer array `answer` of size `n` where `answer[i] = |leftSum[i] - rightSum[i]|`.

**Example 1:**
    
    
    **Input:** nums = [10,4,8,3]
    **Output:** [15,1,11,22]
    **Explanation:** The array leftSum is [0,10,14,22] and the array rightSum is [15,11,3,0].
    The array answer is [|0 - 15|,|10 - 11|,|14 - 3|,|22 - 0|] = [15,1,11,22].
    

**Example 2:**
    
    
    **Input:** nums = [1]
    **Output:** [0]
    **Explanation:** The array leftSum is [0] and the array rightSum is [0].
    The array answer is [|0 - 0|] = [0].
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `1 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2574_LeftAndRightSumDifferences_Approach1.java`](./Solution2574_LeftAndRightSumDifferences_Approach1.java)

```java
import java.util.*;

public class Solution2574_LeftAndRightSumDifferences_Approach1 {

    public int[] leftRightDifference(int[] nums) {
        int n = nums.length;
        int[] ans = new int[n];

        int leftSum = 0;
        for (int i = 0; i < n; ++i) {
            ans[i] = leftSum;
            leftSum += nums[i];
        }

        int rightSum = 0;
        for (int i = n - 1; i >= 0; --i) {
            ans[i] = Math.abs(ans[i] - rightSum);
            rightSum += nums[i];
        }

        return ans;
    }
}
```

### 💡 Approach 2: beats 100% | running left sum and right sum | video solution available — [`Solution2574_LeftAndRightSumDifferences_Approach2.java`](./Solution2574_LeftAndRightSumDifferences_Approach2.java)

#### 📝 Explanation

**Intuition**

steps:
1. as we know for index i=0, right_sum = total_sum - nums[0] and left_sum=0
2. so we first find right_sum = total_sum
3. then when we process each index,
- we do right_sum - nums[i], which gives the sum of all elements to the right of index i
- then we find abs(left_sum - right_sum)
- add nums[i] to the left_sum, so this will us the sum of all elements to the left of the next index

**Complexity**

- Time complexity:
O(n)

- Space complexity:
O(1)

_Explanation source: [original post](https://leetcode.com/problems/left-and-right-sum-differences/solutions/8316189/)_

```java
import java.util.*;

public class Solution2574_LeftAndRightSumDifferences_Approach2 {
    public int[] leftRightDifference(int[] nums) {
        int rightSum = 0;

        for (int num : nums) {
            rightSum += num;
        }

        int leftSum = 0;
        int[] result = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            rightSum -= nums[i];
            result[i] = Math.abs(leftSum - rightSum);
            leftSum += nums[i];
        }

        return result;
    }
}
```

### 💡 Approach 3: 0ms | Beats 100.00% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution2574_LeftAndRightSumDifferences_Approach3.java`](./Solution2574_LeftAndRightSumDifferences_Approach3.java)

#### 📝 Explanation

---

**Approach**

1. Calculate the total sum of the array and store it in `rightSum`.
2. Initialize `leftSum = 0`.
3. Create an answer array.
4. Traverse the array from left to right.
5. Before processing the current index, remove the current element from `rightSum`.
6. Now:

   * `leftSum` contains the sum of elements to the left.
   * `rightSum` contains the sum of elements to the right.
7. Store `abs(leftSum - rightSum)` in the answer array.
8. Add the current element to `leftSum`.
9. Return the answer array.

---

_Explanation source: [original post](https://leetcode.com/problems/left-and-right-sum-differences/solutions/8316246/)_

```java
import java.util.*;

public class Solution2574_LeftAndRightSumDifferences_Approach3 {
    public int[] leftRightDifference(int[] nums) {
        
        int n = nums.length;

        int rightSum = 0;
        for (int num : nums) {
            rightSum += num;
        }

        int leftSum = 0;

        int[] ans = new int[n];

        for (int i = 0; i < n; i++) {

            rightSum -= nums[i];

            ans[i] = Math.abs(leftSum - rightSum);

            leftSum += nums[i];
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2574_LeftAndRightSumDifferences_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2574_left_and_right_sum_differences/java/Solution2574_LeftAndRightSumDifferences_Approach1Test.java)
- [`Solution2574_LeftAndRightSumDifferences_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2574_left_and_right_sum_differences/java/Solution2574_LeftAndRightSumDifferences_Approach2Test.java)
- [`Solution2574_LeftAndRightSumDifferences_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2574_left_and_right_sum_differences/java/Solution2574_LeftAndRightSumDifferences_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
