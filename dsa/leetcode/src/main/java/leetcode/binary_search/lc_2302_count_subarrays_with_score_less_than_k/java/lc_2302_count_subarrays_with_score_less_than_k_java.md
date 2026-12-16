<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2302 — Count Subarrays With Score Less Than K

### *Binary Search · Array, Binary Search, Sliding Window, Prefix Sum*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2302** | 🔴 Hard | Array, Binary Search, Sliding Window, Prefix Sum | [`Solution2302_CountSubarraysWithScoreLessThanK_Approach1.java`](./Solution2302_CountSubarraysWithScoreLessThanK_Approach1.java) · [`Solution2302_CountSubarraysWithScoreLessThanK_Approach2.java`](./Solution2302_CountSubarraysWithScoreLessThanK_Approach2.java) · [`Solution2302_CountSubarraysWithScoreLessThanK_Approach3.java`](./Solution2302_CountSubarraysWithScoreLessThanK_Approach3.java) | [Open Problem](https://leetcode.com/problems/count-subarrays-with-score-less-than-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

The **score** of an array is defined as the **product** of its sum and its length.

  * For example, the score of `[1, 2, 3, 4, 5]` is `(1 + 2 + 3 + 4 + 5) * 5 = 75`.



Given a positive integer array `nums` and an integer `k`, return _the**number of non-empty subarrays** of_ `nums` _whose score is**strictly less** than_ `k`.

A **subarray** is a contiguous sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [2,1,4,3,5], k = 10
    **Output:** 6
    **Explanation:**
    The 6 subarrays having scores less than 10 are:
    - [2] with score 2 * 1 = 2.
    - [1] with score 1 * 1 = 1.
    - [4] with score 4 * 1 = 4.
    - [3] with score 3 * 1 = 3. 
    - [5] with score 5 * 1 = 5.
    - [2,1] with score (2 + 1) * 2 = 6.
    Note that subarrays such as [1,4] and [4,3,5] are not considered because their scores are 10 and 36 respectively, while we need scores strictly less than 10.

**Example 2:**
    
    
    **Input:** nums = [1,1,1], k = 5
    **Output:** 5
    **Explanation:**
    Every subarray except [1,1,1] has a score less than 5.
    [1,1,1] has a score (1 + 1 + 1) * 3 = 9, which is greater than 5.
    Thus, there are 5 subarrays having scores less than 5.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= 10^5`
  * `1 <= k <= 10^15`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2302_CountSubarraysWithScoreLessThanK_Approach1.java`](./Solution2302_CountSubarraysWithScoreLessThanK_Approach1.java)

```java
import java.util.*;

public class Solution2302_CountSubarraysWithScoreLessThanK_Approach1 {

    public long countSubarrays(int[] nums, long k) {
        int n = nums.length;
        long res = 0, total = 0;
        for (int i = 0, j = 0; j < n; j++) {
            total += nums[j];
            while (i <= j && total * (j - i + 1) >= k) {
                total -= nums[i];
                i++;
            }
            res += j - i + 1;
        }
        return res;
    }
}
```

### 💡 Approach 2: Sliding Window In-Depth |✅With Images |🚶‍♂️Example Walkthrough [C++/Python/Java] — [`Solution2302_CountSubarraysWithScoreLessThanK_Approach2.java`](./Solution2302_CountSubarraysWithScoreLessThanK_Approach2.java)

#### 📝 Explanation

**🤔 Understanding the Problem**

- We're given an array `nums` and an integer `k` and we need to find the number of subarrays which have `subarray sum * subarray length < k`
- **For example :** if `k = 20` some valid subarrays are,
    - `[1, 2, 3]` as `(1 + 2 + 3) * 3 = 18` & `18 < k`
    - `[2, 5]` as `(2 + 5) * 3 = 21` & `21 < k`
    - And so on..
---
**🐢 Two Pointers / Brute Force [TLE]**

- The brute force approach is to simply traverse through all possible subarrays and count the number of subarrays where the condition given in the problem statement is satisfied.
- Although this gives the status **Time Limit Exceeded** due to the **high constraints :** `2 <= nums.length <= 10⁵`
- **🕒 Time Complexity →** $$O(n^2)$$
- **💾 Space Complexity →** $$O(1)$$
---
**🛠️ Brute Force Implementation**

---
**🚀 Using Sliding Window**

- We use **4 tracking variables** here
    - **sum →** Tracks the running sum
    - **left →** left pointer or left end of the current window
    - **right →** right pointer or right end of the current window
    - **count →** accumulates the number of valid subarrays
- We start traversing over `nums` using a for `right` loop and expanding our window towards the right.
- While our window is invalid, that is, the product of the **sum** of the elements in the window and its **length** `>= k`, we keep **removing** the elements from the **left** and reducing the **length & sum** of the window.
- And then compute `count = right - left + 1`, or add the number of valid subarrays with `(sum * length) < k` ending at `right`.
- For example : for the subarray `[1, 5, 7]` & `k = 25`
    - Since the sum here = `1 + 5 + 7 = 13` & `length = 3`
    - So we will remove elements from the left / reduce the size of the window.
    -  At `left = 0`, we first remove `nums[left] = nums[0] = 1`
    - Now the subarray is `[5, 7]`, with `sum = 12` & `length = 2`
    - And `(12 * 2) < k = 24 < 25` so this is a valid subarray.
    - We simply add `right - left + 1` to the count that is, `2 - 1 + 1 = 2`
    - And the 2 valid subarrays here are `[5, 7]` and `[7]`
- **🕒 Time Complexity →** $$O(n)$$
- **💾 Space Complexity →** $$O(1)$$
---
**🚶‍♂️Example Walkthrough**

- For `nums = [1,2,3]`, `k = 10`
- Initialize:
  - `sum = 0`, `left = 0`, `count = 0`
- **Step 1:**
  - `right = 0`
  - `sum += nums[0]` → `sum = 1`
  - Checking : `sum * (right - left + 1) = 1 * (0 - 0 + 1) = 1`
  - `1 < 10` → so **valid**
  - Adding `(right - left + 1) = 1` to the **count**
  - `count = 1`

- **Step 2:**
  - `right = 1`
  - `sum += nums[1]` → `sum = 3`
  - Checking : `sum * (right - left + 1) = 3 * (1-0+1) = 6`
  - `6 < 10` → so its **valid**
  - Adding `(right - left + 1) = 2` to the **count**
  - `count = 3`

- **Step 3:**
  - `right = 2`
  - `sum += nums[2]` → `sum = 6`
  - Checking : `sum * (right - left + 1) = 6 * (2-0+1) = 18`
  - `18 >= 10` → so its **invalid**

  - Shrinking the window from **left** :
    - `sum -= nums[left]` → `sum = 5`
    - `left = 1`
  - Checking again: `sum * (right - left + 1) = 5 * (2-1+1) = 10`
  - as `10 >= 10` → so its **invalid**

  - Shrinking the window from **left** :
    - `sum -= nums[left]` → `sum = 3`
    - `left = 2`
  - Checking again: `sum * (right - left + 1) = 3 * (2-2+1) = 3`
  - `3 < 10` → so its **valid**

  - Adding `(right - left + 1) = 1` to the **count**
  - `count = 4`
- Therefore the final Answer is **count = 4**
---
**💻 Sliding Window Implementation**

_Explanation source: [original post](https://leetcode.com/problems/count-subarrays-with-score-less-than-k/solutions/6693757/)_

```java
import java.util.*;

public class Solution2302_CountSubarraysWithScoreLessThanK_Approach2 {
    public long countSubarrays(int[] nums, long k) {
        long count = 0;
        for (int right = 0; right < nums.length; right++) {
            long sum = 0;
            for (int left = right; left < nums.length; left++) {
                sum += nums[left];
                if (sum * (left - right + 1) < k) {
                    count++;
                }
            }
        }
        return count;
    }
}
```

### 💡 Approach 3: 🔥BEATS 💯 % 🎯 |✨SUPER EASY BEGINNERS 👏| JAVA | C | C++ | PYTHON| JAVASCRIPT | DART  — [`Solution2302_CountSubarraysWithScoreLessThanK_Approach3.java`](./Solution2302_CountSubarraysWithScoreLessThanK_Approach3.java)

#### 📝 Explanation

---

---

**BruteForce (TLE)**

-----

-----

**Optmise**

---

**🧠 Intuition**

If the *average* of a subarray must be **less than** `k`, we realize:

which can be rewritten as:

Thus, instead of calculating the average every time, **we can work with the sum directly** and maintain a **sliding window** to ensure that the condition holds efficiently.

---

**⚙️ Approach**

- Use a **two-pointer sliding window**:
  - Expand the window by moving the `right` pointer.
  - Maintain the current sum of the window.
  - If the condition `sum * (length of window) >= k` is **violated**, shrink the window from the left (`left++`) while adjusting the sum.
- For each valid `right`, all subarrays ending at `right` and starting between `left` and `right` (inclusive) are valid, so we add `(right - left + 1)` to the result.

---

**📊 Complexity**

- **Time Complexity:** $$O(n)$$
  Each element is processed at most twice — once when expanding the right pointer, once when moving the left pointer.

- **Space Complexity:** $$O(1)$$
  Only a few integers are used for pointers and sum, no extra memory depending on input size.

---

**DRY RUN**

---

Suppose:

Now let's **simulate step-by-step**:

---

**Initialization**

- `n = 3`
- `left = 0`
- `sum = 0`
- `count = 0`

---

**First iteration (`right = 0`)**

- `sum += nums[0] = 1`
  - Now `sum = 1`
- Check:
  `sum * (right - left + 1) = 1 * (0 - 0 + 1) = 1`
  - `1 < 4` → OK (no while loop).
- Now:
  `count += (right - left + 1) = 0 + (0 - 0 + 1) = 1`
- So `count = 1`

---

**Second iteration (`right = 1`)**

- `sum += nums[1] = 2`
  - Now `sum = 3`
- Check:
  `sum * (right - left + 1) = 3 * (1 - 0 + 1) = 3 * 2 = 6`
  - `6 >= 4` → **NOT OK** → **enter while loop**.
- Inside while loop:
  - `sum -= nums[left] = 3 - 1 = 2`
  - `left++` → `left = 1`
- Now check again:
  - `sum * (right - left + 1) = 2 * (1 - 1 + 1) = 2`
  - `2 < 4` → OK (exit while loop).
- Now:
  `count += (right - left + 1) = 1 + (1 - 1 + 1) = 1 + 1 = 2`
- So `count = 3`

---

**Third iteration (`right = 2`)**

- `sum += nums[2] = 1`
  - Now `sum = 3`
- Check:
  `sum * (right - left + 1) = 3 * (2 - 1 + 1) = 3 * 2 = 6`
  - `6 >= 4` → **NOT OK** → **enter while loop**.
- Inside while loop:
  - `sum -= nums[left] = 3 - 2 = 1`
  - `left++` → `left = 2`
- Now check again:
  - `sum * (right - left + 1) = 1 * (2 - 2 + 1) = 1`
  - `1 < 4` → OK (exit while loop).
- Now:
  `count += (right - left + 1) = 3 + (2 - 2 + 1) = 3 + 1 = 4`

---

**Final values**

- `left = 2`
- `sum = 1`
- `count = 4`

---

**Final Answer**

---

**Summary**

The **valid subarrays** are:
- `[1]` → `sum * length = 1 * 1 = 1 < 4`
- `[2]` → `sum * length = 2 * 1 = 2 < 4`
- `[1]` → `sum * length = 1 * 1 = 1 < 4`
- `[2,1]` → (this was temporarily checked but pruned by the while loop)

Thus, 4 valid subarrays total.

---

**Why is this approach used?**

This code uses a **two-pointers (sliding window)** technique to efficiently find how many **subarrays** have
`sum of elements * number of elements < k`.

Instead of checking all O(n²) subarrays, it **adjusts the window dynamically** to stay within the constraint.

---
 {:style='width:250px'}

_Explanation source: [original post](https://leetcode.com/problems/count-subarrays-with-score-less-than-k/solutions/6694454/)_

```java
import java.util.*;

public class Solution2302_CountSubarraysWithScoreLessThanK_Approach3 {
  int countSubarrays(List<int> nums, int k) {
    int n = nums.length;
    List<int> prefixSum = List.filled(n + 1, 0);

    // Build prefix sum array
    for (int i = 0; i < n; i++) {
      prefixSum[i + 1] = prefixSum[i] + nums[i];
    }

    int count = 0;

    // Check every subarray
    for (int start = 0; start < n; start++) {
      for (int end = start; end < n; end++) {
        int sum = prefixSum[end + 1] - prefixSum[start];
        int length = end - start + 1;
        if (sum * length < k) {
          count++;
        }
      }
    }

    return count;
  }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2302_CountSubarraysWithScoreLessThanK_Approach1Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2302_count_subarrays_with_score_less_than_k/java/Solution2302_CountSubarraysWithScoreLessThanK_Approach1Test.java)
- [`Solution2302_CountSubarraysWithScoreLessThanK_Approach2Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2302_count_subarrays_with_score_less_than_k/java/Solution2302_CountSubarraysWithScoreLessThanK_Approach2Test.java)
- [`Solution2302_CountSubarraysWithScoreLessThanK_Approach3Test.java`](../../../../../../test/java/leetcode/binary_search/lc_2302_count_subarrays_with_score_less_than_k/java/Solution2302_CountSubarraysWithScoreLessThanK_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
