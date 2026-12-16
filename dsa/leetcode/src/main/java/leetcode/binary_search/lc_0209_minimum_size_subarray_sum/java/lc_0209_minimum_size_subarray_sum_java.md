<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #209 — Minimum Size Subarray Sum

### *Binary Search · Array, Binary Search, Sliding Window, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#209** | 🟡 Medium | Array, Binary Search, Sliding Window, Prefix Sum | [`Solution0209_MinimumSizeSubarraySum_Approach1.java`](./Solution0209_MinimumSizeSubarraySum_Approach1.java) · [`Solution0209_MinimumSizeSubarraySum_Approach2.java`](./Solution0209_MinimumSizeSubarraySum_Approach2.java) · [`Solution0209_MinimumSizeSubarraySum_Approach3.java`](./Solution0209_MinimumSizeSubarraySum_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-size-subarray-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array of positive integers `nums` and a positive integer `target`, return _the**minimal length** of a __subarray_ _whose sum is greater than or equal to_ `target`. If there is no such subarray, return `0` instead.

**Example 1:**
    
    
    **Input:** target = 7, nums = [2,3,1,2,4,3]
    **Output:** 2
    **Explanation:** The subarray [4,3] has the minimal length under the problem constraint.
    

**Example 2:**
    
    
    **Input:** target = 4, nums = [1,4,4]
    **Output:** 1
    

**Example 3:**
    
    
    **Input:** target = 11, nums = [1,1,1,1,1,1,1,1]
    **Output:** 0
    

**Constraints:**

  * `1 <= target <= 10^9`
  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^4`



**Follow up:** If you have figured out the `O(n)` solution, try coding another solution of which the time complexity is `O(n log(n))`.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0209_MinimumSizeSubarraySum_Approach1.java`](./Solution0209_MinimumSizeSubarraySum_Approach1.java)

```java
import java.util.*;

public class Solution0209_MinimumSizeSubarraySum_Approach1 {
    public int minSubArrayLen(int target, int[] nums) {
        int left = 0, right = 0, sumOfCurrentWindow = 0;
        int res = Integer.MAX_VALUE;

        for(right = 0; right < nums.length; right++) {
            sumOfCurrentWindow += nums[right];

            while (sumOfCurrentWindow >= target) {
                res = Math.min(res, right - left + 1);
                sumOfCurrentWindow -= nums[left++];
            }
        }

        return res == Integer.MAX_VALUE ? 0 : res;
    }
}
```

### 💡 Approach 2: 【Video】Sliding Window Solution — [`Solution0209_MinimumSizeSubarraySum_Approach2.java`](./Solution0209_MinimumSizeSubarraySum_Approach2.java)

#### 📝 Explanation

**Intuition**

Using Sliding Window

**Solution Video**

**⭐️⭐️ Don't forget to subscribe to my channel! ⭐️⭐️**

Thank you for your support!

---

**Approach**

We need to find minimum length of subarray whose sum is greater than or equal to target, so let's create a left pointer and a right pointer.

`cur_sum` is total number of between left and right.
`min_len` is current minimum length of subarray which is a return value.

Basically, we iterate through all numbers one by one with the `right` pointer and add a right number to `cur_sum`.

First of all, we find `2` at index `0`.

Next, check

If we meet the condition, it's time to compare current length with `min_len`.

But currently

Just move right to next.

Now we meet `cur_sum >= target`. It's time to compare current length with `min_len`

---

- Why did we set inf to `min_len`?

That's because any number greater than target could be the first answer. If we find only one length, that should be return value, so we need to keep the first length we found.

---

`cur_sum` is greater than target. Before we move next, we should reduce numbers from `cur_sum`, because if we add some number, length of the current range will expand. That is definitely not answer. That's why we make the current range short.

Move `left` to next, but don't forget to subtract `2`(= index 0) from `cur_sum`, because when `left` pointer moves to index `1`, `2`(= index 0) should be out of bounds of current range between `left` and `right`.

Subtract `2` from `cur_sum`

Move next,

cur_sum is `10`. Let's shorten the range.

still `7`. we should check length of current array.

Move `right` pointer next.
`
cur_sum is `9`. Let's shorten the range.

Then finish iteration.

Be careful, if you reach `return`, that means there is no suitable subarray. In this case return 0

---

**Complexity**

- Time complexity: $$O(n)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(1)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Step by Step Algorithm**

**Step 1: Initialize Variables**

- `min_len`: Tracks the smallest subarray length found. Initially set to infinity (`float("inf")`) to represent an impossibly large number.
- `left`: The left boundary of the sliding window, initialized to 0.
- `cur_sum`: Accumulates the sum of the current subarray, starting at 0.

**Step 2: Loop Through the Array (Right Boundary)**

The `for` loop iterates through each element of `nums` using `right` as the index (representing the right boundary of the sliding window). During each iteration, the value at `nums[right]` is added to `cur_sum`.

**Step 3: Shrink the Window While Sum Exceeds Target**

This `while` loop checks if the current sum (`cur_sum`) is greater than or equal to the `target`. If so, it means the current subarray from `left` to `right` has a valid sum, and we will try to reduce the window size to find the smallest possible valid subarray.

**Step 4: Update Minimum Length**

If the current subarray length (from `left` to `right`) is smaller than the previously recorded `min_len`, we update `min_len` to this new value.

**Step 5: Adjust the Left Boundary**

After updating the minimum length, we move the left boundary of the window to the right by incrementing `left` and subtracting the value of `nums[left]` from `cur_sum`. This process shrinks the window to potentially find a smaller valid subarray.

**Step 6: Return the Result**

Finally, if `min_len` was updated from its initial value of infinity, the function returns `min_len`. If it wasn't updated, meaning no valid subarray was found, the function returns `0`.

This algorithm efficiently finds the minimum length of a subarray with a sum greater than or equal to `target` using a sliding window technique.

---

**⭐️ Subscribe URL**

**⭐️ Related question**

**76 - Minimum Window Substring**

_Explanation source: [original post](https://leetcode.com/problems/minimum-size-subarray-sum/solutions/6743935/)_

```java
import java.util.*;

public class Solution0209_MinimumSizeSubarraySum_Approach2 {
    public int minSubArrayLen(int target, int[] nums) {
        int minLen = Integer.MAX_VALUE;
        int left = 0;
        int curSum = 0;

        for (int right = 0; right < nums.length; right++) {
            curSum += nums[right];

            while (curSum >= target) {
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                }
                curSum -= nums[left];
                left++;
            }
        }
        
        return minLen != Integer.MAX_VALUE ? minLen : 0;        
    }
}
```

### 💡 Approach 3: Easy Approach || Beats 100 % || Sliding Window — [`Solution0209_MinimumSizeSubarraySum_Approach3.java`](./Solution0209_MinimumSizeSubarraySum_Approach3.java)

```java
import java.util.*;

public class Solution0209_MinimumSizeSubarraySum_Approach3 {
    public int minSubArrayLen(int target, int[] nums) {
        int l = 0, s = 0, m = Integer.MAX_VALUE;
        for (int r = 0; r < nums.length; r++) {
            s += nums[r];
            while (s >= target) {
                m = Math.min(m, r - l + 1);
                s -= nums[l++];
            }
        }
        return (m == Integer.MAX_VALUE) ? 0 : m;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0209_MinimumSizeSubarraySum_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0209_minimum_size_subarray_sum/java/Solution0209_MinimumSizeSubarraySum_Approach1Test.java)
- [`Solution0209_MinimumSizeSubarraySum_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0209_minimum_size_subarray_sum/java/Solution0209_MinimumSizeSubarraySum_Approach2Test.java)
- [`Solution0209_MinimumSizeSubarraySum_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_0209_minimum_size_subarray_sum/java/Solution0209_MinimumSizeSubarraySum_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
