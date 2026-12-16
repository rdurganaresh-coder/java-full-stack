<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1802 — Maximum Value at a Given Index in a Bounded Array

### *Binary Search · Math, Binary Search, Greedy*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1802** | 🟡 Medium | Math, Binary Search, Greedy | [`Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach1.java`](./Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach1.java) · [`Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach2.java`](./Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximum-value-at-a-given-index-in-a-bounded-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given three positive integers: `n`, `index`, and `maxSum`. You want to construct an array `nums` (**0-indexed**)**** that satisfies the following conditions:

  * `nums.length == n`
  * `nums[i]` is a **positive** integer where `0 <= i < n`.
  * `abs(nums[i] - nums[i+1]) <= 1` where `0 <= i < n-1`.
  * The sum of all the elements of `nums` does not exceed `maxSum`.
  * `nums[index]` is **maximized**.



Return `nums[index]`_of the constructed array_.

Note that `abs(x)` equals `x` if `x >= 0`, and `-x` otherwise.

**Example 1:**
    
    
    **Input:** n = 4, index = 2,  maxSum = 6
    **Output:** 2
    **Explanation:** nums = [1,2,_**2**_ ,1] is one array that satisfies all the conditions.
    There are no arrays that satisfy all the conditions and have nums[2] == 3, so 2 is the maximum nums[2].
    

**Example 2:**
    
    
    **Input:** n = 6, index = 1,  maxSum = 10
    **Output:** 3
    

**Constraints:**

  * `1 <= n <= maxSum <= 10^9`
  * `0 <= index < n`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach1.java`](./Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach1.java)

```java
import java.util.*;

public class Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach1 {
    private long getSum(int index, int value, int n) {
        long count = 0;
        
        // On index's left:
        // If value > index, there are index + 1 numbers in the arithmetic sequence:
        // [value - index, ..., value - 1, value].
        // Otherwise, there are value numbers in the arithmetic sequence:
        // [1, 2, ..., value - 1, value], plus a sequence of length (index - value + 1) of 1s. 
        if (value > index) {
            count += (long)(value + value - index) * (index + 1) / 2;
        } else {
            count += (long)(value + 1) * value / 2 + index - value + 1;
        };
        // On index's right:
        // If value >= n - index, there are n - index numbers in the arithmetic sequence:
        // [value, value - 1, ..., value - n + 1 + index].
        // Otherwise, there are value numbers in the arithmetic sequence:
        // [value, value - 1, ..., 1], plus a sequence of length (n - index - value) of 1s. 
        if (value >= n - index) {
            count += (long)(value + value - n + 1 + index) * (n - index) / 2;
        } else {
            count += (long)(value + 1) * value / 2 + n - index - value;
        }   
        
        return count - value;
        
    }
    public int maxValue(int n, int index, int maxSum) {
        int left = 1, right = maxSum;
        while (left < right) {
            int mid = (left + right + 1) / 2;
            if (getSum(index, mid, n) <= maxSum) {
                left = mid;
            } else {
                right = mid - 1;
            }
        }
        
        return left;
    }
}
```

### 💡 Approach 2: [Beats 100% 🔥] | Using Basic Maths | Java, Python, C++, JavaScript — [`Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach2.java`](./Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach2.java)

#### 📝 Explanation

**💡 Intuition**

We're building an array of length `n` with constraints:
- All values ≥ 1
- The sum ≤ `maxSum`
- Maximize the value at `index`
This forms a **pyramid shape** centered at `index`. We use **binary search** on the max value at `index`, and simulate the total sum using arithmetic progression formulas on the left and right sides.

---

**🛠️ Approach**

- Binary search for max value at `index` from 0 to `maxSum`
- For each guess `mid`, simulate total sum:
  - Left side decreases down to 1 or until boundary.
  - Right side does the same.
- Use formula for sum of arithmetic sequence.
- If total sum ≤ `maxSum`, it’s a valid candidate.

---

**⏱️ Complexity**

- **Time Complexity:** $$O(\log(\text{maxSum}))$$
- **Space Complexity:** $$O(1)$$

---

---

**✅ Code**

`

_Explanation source: [original post](https://leetcode.com/problems/maximum-value-at-a-given-index-in-a-bounded-array/solutions/8647625/)_

```java
import java.util.*;

public class Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach2 {
    public int maxValue(int n, int index, int maxSum) {
        int l = 0, r = maxSum, result = 1;
        while (l <= r) {
            int mid = l + (r - l) / 2;
            if (isValid(n, index, maxSum, mid)) {
                l = mid + 1;
                result = mid;
            } else {
                r = mid - 1;
            }
        }
        return result;
    }

    static boolean isValid(int n, int index, int maxSum, int mid) {
        long left = 0, right = 0;

        if (mid > index) {
            long first = mid - index;
            long last = mid - 1;
            left = (first + last) * index / 2;
        } else {
            long ones = index - (mid - 1);
            left = (long)mid * (mid - 1) / 2 + ones;
        }

        int rightCount = n - index - 1;
        if (mid > rightCount) {
            long first = mid - 1;
            long last = mid - rightCount;
            right = (first + last) * rightCount / 2;
        } else {
            long ones = rightCount - (mid - 1);
            right = (long)mid * (mid - 1) / 2 + ones;
        }

        return left + mid + right <= maxSum;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1802_maximum_value_at_a_given_index_in_a_bounded_array/java/Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach1Test.java)
- [`Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_1802_maximum_value_at_a_given_index_in_a_bounded_array/java/Solution1802_MaximumValueAtAGivenIndexInABoundedArray_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
