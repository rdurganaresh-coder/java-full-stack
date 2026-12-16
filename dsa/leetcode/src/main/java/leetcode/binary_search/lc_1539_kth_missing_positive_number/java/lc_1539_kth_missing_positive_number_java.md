<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #1539 — Kth Missing Positive Number

### *Binary Search · Array, Binary Search*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1539** | 🟢 Easy | Array, Binary Search | [`Solution1539_KthMissingPositiveNumber.java`](./Solution1539_KthMissingPositiveNumber.java) | [Open Problem](https://leetcode.com/problems/kth-missing-positive-number/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an array `arr` of positive integers sorted in a **strictly increasing order** , and an integer `k`.

Return _the_ `k^th` _**positive** integer that is **missing** from this array._

**Example 1:**
    
    
    **Input:** arr = [2,3,4,7,11], k = 5
    **Output:** 9
    **Explanation:** The missing positive integers are [1,5,6,8,9,10,12,13,...]. The 5^th missing positive integer is 9.
    

**Example 2:**
    
    
    **Input:** arr = [1,2,3,4], k = 2
    **Output:** 6
    **Explanation:** The missing positive integers are [5,6,7,...]. The 2^nd missing positive integer is 6.
    

**Constraints:**

  * `1 <= arr.length <= 1000`
  * `1 <= arr[i] <= 1000`
  * `1 <= k <= 1000`
  * `arr[i] < arr[j]` for `1 <= i < j <= arr.length`



**Follow up:**

Could you solve this problem in less than O(n) complexity?

---

## ☕ Java Solutions

### 💡 Approach 1: Binary Search || O(log N) Beats 100% || Standard Solution || Easy Explanation✅ — [`Solution1539_KthMissingPositiveNumber.java`](./Solution1539_KthMissingPositiveNumber.java)

#### 📝 Explanation

**Intuition**

The problem asks for the $k^{th}$ missing positive integer.
A naive approach would be to iterate through numbers $1, 2, 3...$ and check if they are missing, which takes $O(N)$ or $O(k)$. However, since the array is **sorted**, we can use **Binary Search** to solve it in $O(\log N)$.

The key insight is figuring out how many numbers are missing *before* any index `i`.
In a complete, non-missing array (e.g., `[1, 2, 3, 4]`), the value at index `i` should be `i + 1`.
Therefore, at any specific index `i` in our input array:
$$Missing\ Count = arr[i] - (i + 1)$$

**Approach**

1.  **Binary Search:** We want to find the index where the missing count crosses the threshold `k`.
2.  **Algorithm:**
    * Initialize `start = 0`, `end = arr.length - 1`.
    * Calculate `mid`.
    * Compute `missing = arr[mid] - (mid + 1)`.
    * **If `missing < k`:** We haven't skipped enough numbers yet. The $k^{th}$ missing number is to the right. Move `start = mid + 1`.
    * **If `missing >= k`:** We have skipped too many (or exactly enough). The answer is to the left. Move `end = mid - 1`.
3.  **Final Calculation:**
    * After the loop, `end` points to the last index where `missing < k`.
    * The answer lies between `arr[end]` and `arr[start]`.
    * Mathematical derivation:
        $$Answer = arr[end] + (k - missing\_at\_end)$$
        $$Answer = arr[end] + k - (arr[end] - (end + 1))$$
        $$Answer = arr[end] + k - arr[end] + end + 1$$
        $$Answer = k + end + 1$$
    * Since `start = end + 1`, the formula simplifies to:
        $$Answer = start + k$$

**Complexity**

- Time complexity: $$O(\log N)$$
  We use binary search to reduce the search space by half in each step.

- Space complexity: $$O(1)$$
  We only use a constant amount of extra space.

**Please Upvote**

_Explanation source: [original post](https://leetcode.com/problems/kth-missing-positive-number/solutions/7459175/)_

```java
import java.util.*;

public class Solution1539_KthMissingPositiveNumber {
    public int findKthPositive(int[] arr, int k) {
        int start = 0;
        int end = arr.length - 1;
        
        // Binary Search to find the position where the missing count crosses k
        while (start <= end) {
            int mid = start + (end - start) / 2;
            
            // Calculate how many numbers are missing before the index 'mid'
            // Expected value at index mid is (mid + 1)
            int missingNumbersTillNow = arr[mid] - (mid + 1);
            
            if (missingNumbersTillNow < k) {
                // Not enough missing numbers yet, look to the Right
                start = mid + 1;
            } else {
                // Too many (or exactly k) missing numbers, look to the Left
                end = mid - 1;
            }
        }
        
        // Derivation:
        // The answer is 'k' more than the number of non-missing elements found so far.
        // At the end of the loop, 'start' is the number of elements in the array smaller than the kth missing number.
        // Formula: Result = k + start
        return k + start;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1539_KthMissingPositiveNumberTest.java`](../../../../../../test/java/leetcode/binary_search/lc_1539_kth_missing_positive_number/java/Solution1539_KthMissingPositiveNumberTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
