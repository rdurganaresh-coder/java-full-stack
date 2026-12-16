<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #3254 — Find the Power of K-Size Subarrays I

### *Sliding Window & Two Pointers · Array, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3254** | 🟡 Medium | Array, Sliding Window | [`Solution3254_FindThePowerOfKSizeSubarraysI_Approach1.java`](./Solution3254_FindThePowerOfKSizeSubarraysI_Approach1.java) · [`Solution3254_FindThePowerOfKSizeSubarraysI_Approach2.java`](./Solution3254_FindThePowerOfKSizeSubarraysI_Approach2.java) · [`Solution3254_FindThePowerOfKSizeSubarraysI_Approach3.java`](./Solution3254_FindThePowerOfKSizeSubarraysI_Approach3.java) | [Open Problem](https://leetcode.com/problems/find-the-power-of-k-size-subarrays-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array of integers `nums` of length `n` and a _positive_ integer `k`.

The **power** of an array is defined as:

  * Its **maximum** element if _all_ of its elements are **consecutive** and **sorted** in **ascending** order.
  * -1 otherwise.



You need to find the **power** of all subarrays of `nums` of size `k`.

Return an integer array `results` of size `n - k + 1`, where `results[i]` is the _power_ of `nums[i..(i + k - 1)]`.

**Example 1:**

**Input:** nums = [1,2,3,4,3,2,5], k = 3

**Output:** [3,4,-1,-1,-1]

**Explanation:**

There are 5 subarrays of `nums` of size 3:

  * `[1, 2, 3]` with the maximum element 3.
  * `[2, 3, 4]` with the maximum element 4.
  * `[3, 4, 3]` whose elements are **not** consecutive.
  * `[4, 3, 2]` whose elements are **not** sorted.
  * `[3, 2, 5]` whose elements are **not** consecutive.



**Example 2:**

**Input:** nums = [2,2,2,2,2], k = 4

**Output:** [-1,-1]

**Example 3:**

**Input:** nums = [3,2,3,2,3,2], k = 2

**Output:** [-1,3,-1,3,-1]

**Constraints:**

  * `1 <= n == nums.length <= 500`
  * `1 <= nums[i] <= 10^5`
  * `1 <= k <= n`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3254_FindThePowerOfKSizeSubarraysI_Approach1.java`](./Solution3254_FindThePowerOfKSizeSubarraysI_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**1 Sliding Window (from video, simplest, Beats 60-100%)**

- Complexy: Time O(n) & Space O(n)

**2 Two Pointers + Sliding Window (almost all beats 100%)**

- Complexy: Time O(n) & Space O(n)

**3 Monotonic Queue + Sliding Window**

- Complexy: Time O(n) & Space O(k)

**Bonus: #4 Short Bruteforce**

- Complexy: Time O(n*k) & Space O(n-k+1)

**Explanation**

---

**Intuition**

Problem asks us to look at all possible subarrays of size k in the input array and find their "power":

1. A subarray has "power" equal to its maximum element **IF**:

    - All numbers in it are **consecutive** (like 1,2,3 or 4,5,6)
    - They\'re in ascending order
2. If the numbers aren\'t consecutive or not in order, the power is -1

- If nums = [1,2,3,4] and k = 3
- We look at subarrays: [1,2,3] and [2,3,4]
- Both are consecutive and sorted
- So powers are [3,4] (**maximum of each subarray, result would include the last number of each valid sequence**)

**2 Aproach: Two Pointers + Sliding Window**

1. Initialize result array, `left=0`, `right=1` pointers for sliding window

2. Skip **if** `k=1`, **return** original array since all elements are valid

3. For the sliding window:

    - Check if current sequence breaks consecutiveness `(nums[right] - nums[right-1] != 1)`
    - If broken:
        - Fill **-1** for all invalid sequences in current window
        - Move left pointer to right to start fresh
    - If consecutive and window size reaches **k-1**:
        - Add **nums[right]** to result (last element of valid sequence)
        - Slide window by moving left pointer

Continue until right reaches end of array

Done.

---

**Most common Array Interview Problems**

List based on my research (interviews, reddit, github) Probably not 100% accurate but very close to my recruitments. Leetcode Premium is probably more accurate [I don\'t have]

**Easy:** [[1. Two Sum]](https://leetcode.com/problems/two-sum/solutions/5999466/beats-100-explained-step-by-step-list-most-common-array-inverview) **(common warm-up)** [[121. Best Time to Buy and Sell Stock]](https://leetcode.com/discuss/topic/6027720/solution/) [[88. Merge Sorted Array]](https://leetcode.com/problems/merge-sorted-array/solutions/6031394/beats-100-explained-step-by-step-list-most-common-string-interview-problems) [[27. Remove Element]](https://leetcode.com/problems/remove-element/solutions/6031528/beats-100-explained-step-by-step-list-most-common-array-interview-problems) [[929. Unique Email Addresses]](https://leetcode.com/problems/unique-email-addresses/solutions/6031687/explained-step-by-step-video-list-most-common-array-interview-problems)

**Medium/Hard:** [[15. 3Sum]](https://leetcode.com/problems/3sum?envType=problem-list-v2&envId=atbyk0mj) [[42. Trapping Rain Water]](https://leetcode.com/problems/trapping-rain-water?envType=problem-list-v2&envId=atbyk0mj) [[56. Merge Intervals]](https://leetcode.com/problems/merge-intervals?envType=problem-list-v2&envId=atbyk0mj) [[57. Insert Interval]](https://leetcode.com/problems/insert-interval?envType=problem-list-v2&envId=atbyk0mj) [[46. Permutations]](https://leetcode.com/problems/permutations?envType=problem-list-v2&envId=atbyk0mj) [[53. Maximum Subarray]](https://leetcode.com/problems/maximum-subarray?envType=problem-list-v2&envId=atbyk0mj) [[73. Set Matrix Zeroes]](https://leetcode.com/problems/set-matrix-zeroes?envType=problem-list-v2&envId=atbyk0mj) [[284. Peeking Iterator]](https://leetcode.com/problems/peeking-iterator?envType=problem-list-v2&envId=atbyk0mj)

**[Interview Questions and Answers Repository](https://github.com/RooTinfinite/Interview-questions-and-answers)**

_Explanation source: [original post](https://leetcode.com/problems/find-the-power-of-k-size-subarrays-i/solutions/6049232/)_

```java
import java.util.*;

public class Solution3254_FindThePowerOfKSizeSubarraysI_Approach1 {

    public int[] resultsArray(int[] nums, int k) {
        int length = nums.length;
        int[] result = new int[length - k + 1];

        for (int start = 0; start <= length - k; start++) {
            boolean isConsecutiveAndSorted = true;

            // Check if the current subarray is sorted and consecutive
            for (int index = start; index < start + k - 1; index++) {
                if (nums[index + 1] != nums[index] + 1) {
                    isConsecutiveAndSorted = false;
                    break;
                }
            }

            // If valid, take the maximum of the subarray, otherwise set to -1
            if (isConsecutiveAndSorted) {
                // Maximum element of this subarray
                result[start] = nums[start + k - 1];
            } else {
                result[start] = -1;
            }
        }

        return result;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3254_FindThePowerOfKSizeSubarraysI_Approach2.java`](./Solution3254_FindThePowerOfKSizeSubarraysI_Approach2.java)

```java
import java.util.*;

public class Solution3254_FindThePowerOfKSizeSubarraysI_Approach2 {

    public int[] resultsArray(int[] nums, int k) {
        int length = nums.length;
        int[] result = new int[length - k + 1];
        Deque<Integer> indexDeque = new ArrayDeque<>();

        for (int currentIndex = 0; currentIndex < length; currentIndex++) {
            // Remove elements that are out of the window
            if (
                !indexDeque.isEmpty() &&
                indexDeque.peekFirst() < currentIndex - k + 1
            ) {
                indexDeque.pollFirst();
            }

            // Check if current element breaks the consecutive and sorted condition
            if (
                !indexDeque.isEmpty() &&
                nums[currentIndex] != nums[currentIndex - 1] + 1
            ) {
                indexDeque.clear(); // Invalidate the entire deque if condition breaks
            }

            // Add current element index to the deque
            indexDeque.offerLast(currentIndex);

            // Check if the window is of size k and update result
            if (currentIndex >= k - 1) {
                if (indexDeque.size() == k) { // Valid window of size k
                    result[currentIndex - k + 1] = nums[indexDeque.peekLast()];
                } else {
                    result[currentIndex - k + 1] = -1; // Not valid, return -1
                }
            }
        }

        return result;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution3254_FindThePowerOfKSizeSubarraysI_Approach3.java`](./Solution3254_FindThePowerOfKSizeSubarraysI_Approach3.java)

```java
import java.util.*;

public class Solution3254_FindThePowerOfKSizeSubarraysI_Approach3 {

    public int[] resultsArray(int[] nums, int k) {
        if (k == 1) {
            return nums; // If k is 1, every single element is a valid subarray
        }

        int length = nums.length;
        int[] result = new int[length - k + 1];
        Arrays.fill(result, -1); // Initialize results to -1
        int consecutiveCount = 1; // Count of consecutive elements

        for (int index = 0; index < length - 1; index++) {
            if (nums[index] + 1 == nums[index + 1]) {
                consecutiveCount++;
            } else {
                consecutiveCount = 1; // Reset count if not consecutive
            }

            // If we have enough consecutive elements, update the result
            if (consecutiveCount >= k) {
                result[index - k + 2] = nums[index + 1];
            }
        }

        return result;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3254_FindThePowerOfKSizeSubarraysI_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3254_find_the_power_of_k_size_subarrays_i/java/Solution3254_FindThePowerOfKSizeSubarraysI_Approach1Test.java)
- [`Solution3254_FindThePowerOfKSizeSubarraysI_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3254_find_the_power_of_k_size_subarrays_i/java/Solution3254_FindThePowerOfKSizeSubarraysI_Approach2Test.java)
- [`Solution3254_FindThePowerOfKSizeSubarraysI_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_3254_find_the_power_of_k_size_subarrays_i/java/Solution3254_FindThePowerOfKSizeSubarraysI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
