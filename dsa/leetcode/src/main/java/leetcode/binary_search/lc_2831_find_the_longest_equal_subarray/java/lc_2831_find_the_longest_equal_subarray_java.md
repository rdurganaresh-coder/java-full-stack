<a id="top"></a>

[← Back to Binary Search](../../README.md)

<div align="center">

# 🧩 #2831 — Find the Longest Equal Subarray

### *Binary Search · Array, Hash Table, Binary Search, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-1-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2831** | 🟡 Medium | Array, Hash Table, Binary Search, Sliding Window | [`Solution2831_FindTheLongestEqualSubarray.java`](./Solution2831_FindTheLongestEqualSubarray.java) | [Open Problem](https://leetcode.com/problems/find-the-longest-equal-subarray/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` and an integer `k`.

A subarray is called **equal** if all of its elements are equal. Note that the empty subarray is an **equal** subarray.

Return _the length of the**longest** possible equal subarray after deleting **at most** _`k` _elements from_`nums`.

A **subarray** is a contiguous, possibly empty sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [1,3,2,3,1,3], k = 3
    **Output:** 3
    **Explanation:** It's optimal to delete the elements at index 2 and index 4.
    After deleting them, nums becomes equal to [1, 3, 3, 3].
    The longest equal subarray starts at i = 1 and ends at j = 3 with length equal to 3.
    It can be proven that no longer equal subarrays can be created.
    

**Example 2:**
    
    
    **Input:** nums = [1,1,2,2,1,1], k = 2
    **Output:** 4
    **Explanation:** It's optimal to delete the elements at index 2 and index 3.
    After deleting them, nums becomes equal to [1, 1, 1, 1].
    The array itself is an equal subarray, so the answer is 4.
    It can be proven that no longer equal subarrays can be created.
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `1 <= nums[i] <= nums.length`
  * `0 <= k <= nums.length`

---

## ☕ Java Solutions

### 💡 Approach 1: Starter Template — [`Solution2831_FindTheLongestEqualSubarray.java`](./Solution2831_FindTheLongestEqualSubarray.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Intuition**

Similar to the question and solutions for
- [424. Longest Repeating Character Replacement](https://leetcode.com/problems/longest-repeating-character-replacement/discuss/278271/JavaC%2B%2BPython-Sliding-Window-just-O(n)),
- [2024. Maximize the Confusion of an Exam](https://leetcode.com/problems/maximize-the-confusion-of-an-exam/discuss/1499049/JavaC%2B%2BPython-Sliding-Window-strict-O(n))

Both my solutions are `O(n)`.
99% of other solutions of these two problems is `O(kn)`
where `k = 26` or `k = 2`, is the number of different elements.
<br>

**Explanation**

Assume there is a subarray from `A[i]` to `A[j]`,
`j - i + 1` the size of subarray,
If we want to delete some elements in the subarray to make it equal subarray,
we will keep the elements with the maximum frequency.

We can use a hashmap `count` to count the frequency of each elements,
and we need to delete `j - i + 1 - maxf` elements,
where `maxf` means the max frequency of elements in the subarray.

So now we will slide a window from left to right.
And our task is to find out the max frequency.

Each time a new element `A[j]` coming from right,
and we increment `++count[A[j]]` and update ` maxf = max(maxf, count[A[j]])`.
If `j - i + 1 - maxf > k`,
it means the current too many elements to delete,
so we slide to the next index.

Note that the size of window won\'t decrease,
and `maxf` is actually the max frequency in history (not the current subarray),
you can find this trick in many of my sliding window solutions,
if you keep reading and voting them :)

Finally return `maxf` we found.
<br>

**Q&A**

Question: What if after moving left pointer, the current most element frequency decreases?
Answer: Nothing happen:
`maxf` don\'t change, sliding window size don\'t change.
until we have bigger maxf.
<br>

**Complexity**

Time `O(n)`
Space `O(n)`
<br>

**Java**

**C++**

**Python**

<br>

**More Similar Sliding Window Problems**

Here are some similar sliding window problems.
Also find more explanations and discussion.
Good luck and have fun.

- 2799. [Count Complete Subarrays in an Array](https://leetcode.com/problems/count-complete-subarrays-in-an-array/discuss/3836137/JavaC%2B%2BPython-Sliding-Window-O(n))
- 2779. [Maximum Beauty of an Array After Applying Operation](https://leetcode.com/problems/maximum-beauty-of-an-array-after-applying-operation/discuss/3771308/JavaC%2B%2BPython-Sliding-Window)
- 2730. [Find the Longest Semi-Repetitive Substring](https://leetcode.com/problems/find-the-longest-semi-repetitive-substring/discuss/3629621/JavaC%2B%2BPython-Sliding-Window)
- 2555. [Maximize Win From Two Segments](https://leetcode.com/problems/maximize-win-from-two-segments/discuss/3141449/JavaC%2B%2BPython-DP-%2B-Sliding-Segment-O(n))
- 2537. [Count the Number of Good Subarrays](https://leetcode.com/problems/count-the-number-of-good-subarrays/discuss/3052559/C%2B%2BPython-Sliding-Window)
- 2401. [Longest Nice Subarray](https://leetcode.com/problems/longest-nice-subarray/discuss/2527496/Python-Sliding-Window)
- 2398. [Maximum Number of Robots Within Budget](https://leetcode.com/problems/maximum-number-of-robots-within-budget/discuss/2524838/Python-Sliding-Window-O(n))
- 1838. [Frequency of the Most Frequent Element](https://leetcode.com/problems/frequency-of-the-most-frequent-element/discuss/1175090/JavaC%2B%2BPython-Sliding-Window)
- 1493. [Longest Subarray of 1\'s After Deleting One Element](https://leetcode.com/problems/longest-subarray-of-1s-after-deleting-one-element/discuss/708112/JavaC%2B%2BPython-Sliding-Window-at-most-one-0)
- 1425. [Constrained Subsequence Sum](https://leetcode.com/problems/constrained-subsequence-sum/discuss/597751/JavaC++Python-O(N)-Decreasing-Deque)
- 1358. [Number of Substrings Containing All Three Characters](https://leetcode.com/problems/number-of-substrings-containing-all-three-characters/discuss/516977/JavaC++Python-Easy-and-Concise)
- 1248. [Count Number of Nice Subarrays](https://leetcode.com/problems/count-number-of-nice-subarrays/discuss/419378/JavaC%2B%2BPython-Sliding-Window-atMost(K)-atMost(K-1))
- 1234. [Replace the Substring for Balanced String](https://leetcode.com/problems/replace-the-substring-for-balanced-string/discuss/408978/javacpython-sliding-window/)
- 1004. [Max Consecutive Ones III](https://leetcode.com/problems/max-consecutive-ones-iii/discuss/247564/JavaC%2B%2BPython-Sliding-Window)
-  930. [Binary Subarrays With Sum](https://leetcode.com/problems/binary-subarrays-with-sum/discuss/186683/)
-  992. [Subarrays with K Different Integers](https://leetcode.com/problems/subarrays-with-k-different-integers/discuss/523136/JavaC%2B%2BPython-Sliding-Window)
-  904. [Fruit Into Baskets](https://leetcode.com/problems/fruit-into-baskets/discuss/170740/Sliding-Window-for-K-Elements)
-  862. [Shortest Subarray with Sum at Least K](https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/discuss/143726/C%2B%2BJavaPython-O(N)-Using-Deque)
-  209. [Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/discuss/433123/JavaC++Python-Sliding-Window)
<br>

_Explanation source: [original post](https://leetcode.com/problems/find-the-longest-equal-subarray/solutions/3934172/)_

```java
import java.util.*;

public class Solution2831_FindTheLongestEqualSubarray {
    public int longestEqualSubarray(List<Integer> nums, int k) {
        
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2831_FindTheLongestEqualSubarrayTest.java`](../../../../../../test/java/leetcode/binary_search/lc_2831_find_the_longest_equal_subarray/java/Solution2831_FindTheLongestEqualSubarrayTest.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
