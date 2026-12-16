<a id="top"></a>

[← Back to Stacks & Queues](../../README.md)

<div align="center">

# 🧩 #2104 — Sum of Subarray Ranges

### *Stacks & Queues · Array, Stack, Monotonic Stack*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2104** | 🟡 Medium | Array, Stack, Monotonic Stack | [`Solution2104_SumOfSubarrayRanges_Approach1.java`](./Solution2104_SumOfSubarrayRanges_Approach1.java) · [`Solution2104_SumOfSubarrayRanges_Approach2.java`](./Solution2104_SumOfSubarrayRanges_Approach2.java) | [Open Problem](https://leetcode.com/problems/sum-of-subarray-ranges/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`. The **range** of a subarray of `nums` is the difference between the largest and smallest element in the subarray.

Return _the**sum of all** subarray ranges of _`nums` _._

A subarray is a contiguous **non-empty** sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [1,2,3]
    **Output:** 4
    **Explanation:** The 6 subarrays of nums are the following:
    [1], range = largest - smallest = 1 - 1 = 0 
    [2], range = 2 - 2 = 0
    [3], range = 3 - 3 = 0
    [1,2], range = 2 - 1 = 1
    [2,3], range = 3 - 2 = 1
    [1,2,3], range = 3 - 1 = 2
    So the sum of all ranges is 0 + 0 + 0 + 1 + 1 + 2 = 4.

**Example 2:**
    
    
    **Input:** nums = [1,3,3]
    **Output:** 4
    **Explanation:** The 6 subarrays of nums are the following:
    [1], range = largest - smallest = 1 - 1 = 0
    [3], range = 3 - 3 = 0
    [3], range = 3 - 3 = 0
    [1,3], range = 3 - 1 = 2
    [3,3], range = 3 - 3 = 0
    [1,3,3], range = 3 - 1 = 2
    So the sum of all ranges is 0 + 0 + 0 + 2 + 0 + 2 = 4.
    

**Example 3:**
    
    
    **Input:** nums = [4,-2,-3,4,1]
    **Output:** 59
    **Explanation:** The sum of all subarray ranges of nums is 59.
    

**Constraints:**

  * `1 <= nums.length <= 1000`
  * `-10^9 <= nums[i] <= 10^9`



**Follow-up:** Could you find a solution with `O(n)` time complexity?

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2104_SumOfSubarrayRanges_Approach1.java`](./Solution2104_SumOfSubarrayRanges_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Solution 0, Brute Force**

Time `O(n^3)`
Space `O(1)`
<br>

**Solution 1, Two Loops Solution**

Time `O(n^2)`
Space `O(1)`
<br>

**Java**

**C++**

**Python**

**Solution 2, O(n) Stack Solution**

Follow the explanation in [907. Sum of Subarray Minimums](https://leetcode.com/problems/sum-of-subarray-minimums/discuss/170750/)

**Intuition**

res = sum(A[i] * f(i))
where f(i) is the number of subarrays,
in which A[i] is the minimum.

To get f(i), we need to find out:
left[i], the length of strict bigger numbers on the left of A[i],
right[i], the length of bigger numbers on the right of A[i].

Then,
left[i] + 1 equals to
the number of subarray ending with A[i],
and A[i] is single minimum.

right[i] + 1 equals to
the number of subarray starting with A[i],
and A[i] is the first minimum.

Finally f(i) = (left[i] + 1) * (right[i] + 1)

For [3,1,2,4] as example:
left + 1 = [1,2,1,1]
right + 1 = [1,3,2,1]
f = [1,6,2,1]
res = 3 * 1 + 1 * 6 + 2 * 2 + 4 * 1 = 17

**Explanation**

To calculate left[i] and right[i],
we use two increasing stacks.

It will be easy if you can refer to this problem and my post:
901. Online Stock Span
I copy some of my codes from this solution.

**Complexity**

All elements will be pushed twice and popped at most twice
Time `O(n)`
Space `O(n)`

**Java**

**C++**

**Python**

_Explanation source: [original post](https://leetcode.com/problems/sum-of-subarray-ranges/solutions/1624222/)_

```java
import java.util.*;

public class Solution2104_SumOfSubarrayRanges_Approach1 {

    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long answer = 0;

        for (int left = 0; left < n; ++left) {
            int minVal = nums[left], maxVal = nums[left];
            for (int right = left; right < n; ++right) {
                minVal = Math.min(minVal, nums[right]);
                maxVal = Math.max(maxVal, nums[right]);
                answer += maxVal - minVal;
            }
        }
        return answer;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2104_SumOfSubarrayRanges_Approach2.java`](./Solution2104_SumOfSubarrayRanges_Approach2.java)

```java
import java.util.*;

public class Solution2104_SumOfSubarrayRanges_Approach2 {

    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long answer = 0;
        Stack<Integer> stack = new Stack<>();

        // Find the sum of all the minimum.
        for (int right = 0; right <= n; ++right) {
            while (
                !stack.isEmpty() &&
                (right == n || nums[stack.peek()] >= nums[right])
            ) {
                int mid = stack.peek();
                stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                answer -= (long) nums[mid] * (right - mid) * (mid - left);
            }
            stack.add(right);
        }

        // Find the sum of all the maximum.
        stack.clear();
        for (int right = 0; right <= n; ++right) {
            while (
                !stack.isEmpty() &&
                (right == n || nums[stack.peek()] <= nums[right])
            ) {
                int mid = stack.peek();
                stack.pop();
                int left = stack.isEmpty() ? -1 : stack.peek();
                answer += (long) nums[mid] * (right - mid) * (mid - left);
            }
            stack.add(right);
        }
        return answer;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2104_SumOfSubarrayRanges_Approach1Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2104_sum_of_subarray_ranges/java/Solution2104_SumOfSubarrayRanges_Approach1Test.java)
- [`Solution2104_SumOfSubarrayRanges_Approach2Test.java`](../../../../../../test/java/leetcode/stacks_queues/lc_2104_sum_of_subarray_ranges/java/Solution2104_SumOfSubarrayRanges_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
