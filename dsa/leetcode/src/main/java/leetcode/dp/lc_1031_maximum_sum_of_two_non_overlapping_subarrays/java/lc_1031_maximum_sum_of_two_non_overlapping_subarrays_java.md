<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1031 — Maximum Sum of Two Non-Overlapping Subarrays

### *Dynamic Programming · Array, Dynamic Programming, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1031** | 🟡 Medium | Array, Dynamic Programming, Sliding Window | [`Solution1031_MaximumSumOfTwoNonOverlappingSubarrays.java`](./Solution1031_MaximumSumOfTwoNonOverlappingSubarrays.java) | [Open Problem](https://leetcode.com/problems/maximum-sum-of-two-non-overlapping-subarrays/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` and two integers `firstLen` and `secondLen`, return _the maximum sum of elements in two non-overlapping**subarrays** with lengths _`firstLen` _and_`secondLen`.

The array with length `firstLen` could occur before or after the array with length `secondLen`, but they have to be non-overlapping.

A **subarray** is a **contiguous** part of an array.

**Example 1:**
    
    
    **Input:** nums = [0,6,5,2,2,5,1,9,4], firstLen = 1, secondLen = 2
    **Output:** 20
    **Explanation:** One choice of subarrays is [9] with length 1, and [6,5] with length 2.
    

**Example 2:**
    
    
    **Input:** nums = [3,8,1,3,2,1,8,9,0], firstLen = 3, secondLen = 2
    **Output:** 29
    **Explanation:** One choice of subarrays is [3,8,1] with length 3, and [8,9] with length 2.
    

**Example 3:**
    
    
    **Input:** nums = [2,1,5,6,0,9,5,0,3,8], firstLen = 4, secondLen = 3
    **Output:** 31
    **Explanation:** One choice of subarrays is [5,6,0,9] with length 4, and [0,3,8] with length 3.
    

**Constraints:**

  * `1 <= firstLen, secondLen <= 1000`
  * `2 <= firstLen + secondLen <= 1000`
  * `firstLen + secondLen <= nums.length <= 1000`
  * `0 <= nums[i] <= 1000`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution1031_MaximumSumOfTwoNonOverlappingSubarrays.java`](./Solution1031_MaximumSumOfTwoNonOverlappingSubarrays.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

The below documents a thought process to arrive at a solution with `~O(N)` time and `~O(N)` space where `N` is the length if the input array.

A brute force approach would be:

* pick a starting position for L, calculate the sum
* pick a starting position for M, calculate the sum
* calculate the sum of the sums. Keep track of the maximum thus far.
* Repeat by picking other starting positions

How can we do better? One bottleneck is that to calculate the sum of subarray with a length `M`, it takes `M` array access, and we have to repeat the process multiple times. We can get around it by doing using a previously calculated sum to calculate a new sum. The idea is similar to rolling hash in Rabin-Karp substring matching algorithm.

Let\'s define two arrays `Ls` and `Ms`, where `i`th value is the sum of the subarray of size `L` and `M`, respectively, that begins at `i`.

For an input of `[3,8,1,3,2,1,8,9,0]`, `L=3`, `M=2`,  let\'s consider `Ls` and `Ms`.

| A | 3| 8  | 1  | 3  | 2  | 1  | 8  | 9  | 0  |
|---|---|---|---|---|---|---|---|---|---|
| Ls | 12  | 12  |6   | 6  | 11  | 18  | 17  | 0  | 0  |
| Ms |  11 | 9  | 4  | 5  | 3  | 9  | 17  |9   |0   |

How can we calculate those entries efficiently? If we know the current entry at `Ls[i]`, the next entry is `Ls[i] - A[i-1] + A[i+L-1]`. We discard the leading value, and add the new value at the tail.

Given `Ls` and `Ms`, we can find our answer by the following process

* Pick a position in `Ls[i]`, and find the maximum value in `Ms[i+L ... end]`. Add values.
* Pick a position in `Ms[i]`, and find the maximum value in `Ls[i+L ... end]`. Add values.

What is the bottleneck? The bottleneck is that, to find the maximum value in the remaining eligible subarrays, we need to keep iterating. How can we do better?

Let\'s simply keep track of the maximum `Ms` and `Ls` in `Ms[i...end]` and `Ls[i...end]`. We can use an array to keep track of these values. Let\'s call them `mmax` and `lmax`.

| A | 3| 8  | 1  | 3  | 2  | 1  | 8  | 9  | 0  |
|---|---|---|---|---|---|---|---|---|---|
| Ls | 12  | 12  |6   | 6  | 11  | 18  | 17  | 0  | 0  |
| Ms |  11 | 9  | 4  | 5  | 3  | 9  | 17  |9   |0   |
| lmax |  18 | 18  | 18  | 18  | 18  | 17  | 0  | 0   |0   |
| mmax |  17 | 17  | 17  | 17  | 17  |17  | 9  |0   |0   |

Now, we can pick a starting position of subarray with length `L`, and instantly locate two things that we need to calculate the possible answer:

* the sum of the subarray of length `L`, that begins at the chosen position
* the maximum subarray sum for the eligible subarray with length `M`.

We can apply the same logic by for fixing a starting position of subarray with length `M`.

Below is an implementation of this idea.

Let `N` be the length of `A`, then the code above takes `~O(N)` time and `~O(N)` space.

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-of-two-non-overlapping-subarrays/solutions/913234/)_

```java
import java.util.*;

public class Solution1031_MaximumSumOfTwoNonOverlappingSubarrays {
    public int maxSumTwoNoOverlap(int[] nums, int firstLen, int secondLen) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1031_MaximumSumOfTwoNonOverlappingSubarraysTest.java`](../../../../../../test/java/leetcode/dp/lc_1031_maximum_sum_of_two_non_overlapping_subarrays/java/Solution1031_MaximumSumOfTwoNonOverlappingSubarraysTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
