<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #2163 — Minimum Difference in Sums After Removal of Elements

### *Dynamic Programming · Array, Dynamic Programming, Heap (Priority Queue)*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2163** | 🔴 Hard | Array, Dynamic Programming, Heap (Priority Queue) | [`Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach1.java`](./Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach1.java) · [`Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach2.java`](./Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach2.java) · [`Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach3.java`](./Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-difference-in-sums-after-removal-of-elements/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums` consisting of `3 * n` elements.

You are allowed to remove any **subsequence** of elements of size **exactly** `n` from `nums`. The remaining `2 * n` elements will be divided into two **equal** parts:

  * The first `n` elements belonging to the first part and their sum is `sum_first`.
  * The next `n` elements belonging to the second part and their sum is `sum_second`.



The **difference in sums** of the two parts is denoted as `sum_first - sum_second`.

  * For example, if `sum_first = 3` and `sum_second = 2`, their difference is `1`.
  * Similarly, if `sum_first = 2` and `sum_second = 3`, their difference is `-1`.



Return _the**minimum difference** possible between the sums of the two parts after the removal of _`n` _elements_.

**Example 1:**
    
    
    **Input:** nums = [3,1,2]
    **Output:** -1
    **Explanation:** Here, nums has 3 elements, so n = 1. 
    Thus we have to remove 1 element from nums and divide the array into two equal parts.
    - If we remove nums[0] = 3, the array will be [1,2]. The difference in sums of the two parts will be 1 - 2 = -1.
    - If we remove nums[1] = 1, the array will be [3,2]. The difference in sums of the two parts will be 3 - 2 = 1.
    - If we remove nums[2] = 2, the array will be [3,1]. The difference in sums of the two parts will be 3 - 1 = 2.
    The minimum difference between sums of the two parts is min(-1,1,2) = -1. 
    

**Example 2:**
    
    
    **Input:** nums = [7,9,5,8,1,3]
    **Output:** 1
    **Explanation:** Here n = 2. So we must remove 2 elements and divide the remaining array into two parts containing two elements each.
    If we remove nums[2] = 5 and nums[3] = 8, the resultant array will be [7,9,1,3]. The difference in sums will be (7+9) - (1+3) = 12.
    To obtain the minimum difference, we should remove nums[1] = 9 and nums[4] = 1. The resultant array becomes [7,5,8,3]. The difference in sums of the two parts is (7+5) - (8+3) = 1.
    It can be shown that it is not possible to obtain a difference smaller than 1.
    

**Constraints:**

  * `nums.length == 3 * n`
  * `1 <= n <= 10^5`
  * `1 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach1.java`](./Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach1.java)

```java
import java.util.*;

public class Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach1 {

    public long minimumDifference(int[] nums) {
        int n3 = nums.length;
        int n = n3 / 3;
        long[] part1 = new long[n + 1];
        long sum = 0;
        // max heap (simulate with opposite numbers)
        PriorityQueue<Integer> ql = new PriorityQueue<>((a, b) -> b - a);
        for (int i = 0; i < n; ++i) {
            sum += nums[i];
            ql.add(nums[i]);
        }
        part1[0] = sum;
        for (int i = n; i < n * 2; ++i) {
            sum += nums[i];
            ql.add(nums[i]);
            sum -= ql.poll();
            part1[i - (n - 1)] = sum;
        }

        long part2 = 0;
        // min heap
        PriorityQueue<Integer> qr = new PriorityQueue<>();
        for (int i = n * 3 - 1; i >= n * 2; --i) {
            part2 += nums[i];
            qr.add(nums[i]);
        }
        long ans = part1[n] - part2;
        for (int i = n * 2 - 1; i >= n; --i) {
            part2 += nums[i];
            qr.add(nums[i]);
            part2 -= qr.poll();
            ans = Math.min(ans, part1[i - n] - part2);
        }
        return ans;
    }
}
```

### 💡 Approach 2: ✨Java/C++ | 😉Beats 99%🚀 | 🔺2 Heaps🔻 | 💭With Explanation ✨ — [`Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach2.java`](./Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach2.java)

#### 📝 Explanation

**💡 Intuition**

1. We need to split the array into three equal parts such that the **difference** between the sum of the **left `k` smallest elements** and the **right `k` largest elements** is minimized.
2. We need a **max-heap** to track the `k` smallest elements from the **left**.
3. We need a **min-heap** to track the `k` largest elements from the **right**.

---

**💭Approach**

`n`is the array length
`k = n / 3` dividing into `k` parts
***Why?  -> Array `nums` consisting of `3 * m`  or `n` elements!***

**We maintain two arrays :**
- `leftMins[i]`: sum of the smallest `k` elements from index `0` to `i`
or  `max heap`
- `rightMaxs[i]`: sum of the largest `k` elements from index `i` to the end
or  `min heap`
**Steps**

1. We use a max-heap to build `leftMins` by tracking the smallest `k` elements from the left.
2. We use a min-heap to build `rightMaxs` by tracking the largest `k` elements from the right.
3. Iterate through valid split points and compute:
    ` min(leftMins[i] - rightMaxs[i+1])`
***Why HEAP??
->Maintaining sorted `k` elements manually would be `O(k)` per step → too slow.
->Heaps give `O(log k)` per operation, which is efficient when `k = n/3`***
---

**🚀Complexity**

- **Time Complexity:** $O(n log ( n) )$ ***Why ? -> Heap Operations !***

- **Space Complexity:** $O(n)$

---

**✅ Java and C++ code**

_Explanation source: [original post](https://leetcode.com/problems/minimum-difference-in-sums-after-removal-of-elements/solutions/6972340/)_

```java
import java.util.*;

public class Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach2 {
 public long minimumDifference(int[] nums) {
     int n = nums.length, k = n / 3;
     long[] leftMins = new long[n];   // sum of k smallest from left
     long[] rightMaxs = new long[n];  // sum of k largest from right
     long leftSum = 0, rightSum = 0, minDiff = Long.MAX_VALUE;

     PriorityQueue<Integer> maxLeftHeap = new PriorityQueue<>((a, b) -> b - a); // max-heap
     PriorityQueue<Integer> minRightHeap = new PriorityQueue<>();              // min-heap

     // Build leftMins
     for (int i = 0; i < k; i++) {
         maxLeftHeap.offer(nums[i]);
         leftSum += nums[i];
     }
     leftMins[k - 1] = leftSum;

     for (int i = k; i < n - k; i++) {
         int x = nums[i];
         if (x < maxLeftHeap.peek()) {
             leftSum += x - maxLeftHeap.poll();
             maxLeftHeap.offer(x);
         }
         leftMins[i] = leftSum;
     }

     // Build rightMaxs
     for (int i = n - 1; i >= n - k; i--) {
         minRightHeap.offer(nums[i]);
         rightSum += nums[i];
     }
     rightMaxs[n - k] = rightSum;

     for (int i = n - k - 1; i >= k - 1; i--) {
         int x = nums[i];
         if (x > minRightHeap.peek()) {
             rightSum += x - minRightHeap.poll();
             minRightHeap.offer(x);
         }
         rightMaxs[i] = rightSum;
     }

     // Find minimum difference
     for (int i = k - 1; i < n - k; i++) {
         minDiff = Math.min(minDiff, leftMins[i] - rightMaxs[i + 1]);
     }

     return minDiff;
 }
}
```

### 💡 Approach 3: Best Explanation With Diagram & illustration, no GPT || Heap In Prefix-Suffix, Beats %93.81 — [`Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach3.java`](./Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach3.java)

#### 📝 Explanation

**Video Explanation**

[ Video is in Hindi, English Audio available in setting in few hours ]

**Lecture Notes & Thinking Analogy**

> This notes are hand-written , They are long but if you read you will Understand Solution
This Might have illustration, dry run, concept approaches, etc...

>
<details>
<summary><b>Question Explanation</b> (click)</summary>

</details>

>
<details>
<summary><b>Will Recursion Help ?</b> (click)</summary>

PS. O(N) or O(N log K) is also possible

</details>

>

<details>
<summary><b>Observation Deduction</b> (click)</summary>

</details>

>

> Time complexity: `O( Nlogk )` Space complexity: `O( N )`

_Explanation source: [original post](https://leetcode.com/problems/minimum-difference-in-sums-after-removal-of-elements/solutions/6972594/)_

```java
import java.util.*;

public class Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach3 {
    public long minimumDifference(int[] nums) {
        int n = nums.length;
        int k = n / 3;

        // Step 1: Build prefix sums using max-heap
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        long[] prefix = new long[n];
        long sum = 0;

        // process starting k element
        for (int i = 0; i < k; ++i) {
            maxHeap.add(nums[i]);
            sum += nums[i];
        }
        prefix[k - 1] = sum;

        // process more element and choose k only
        for (int i = k; i < 2 * k; ++i) {
            if (maxHeap.peek() > nums[i]) {
                prefix[i] = prefix[i - 1] - maxHeap.peek() + nums[i];
                maxHeap.poll();
                maxHeap.add(nums[i]);
            } else {
                prefix[i] = prefix[i - 1]; // carry forward the previous sum
            }
        }

        // Step 2: Build suffix sums using min-heap
        PriorityQueue<Integer> minHeap = new PriorityQueue<>();
        long[] suffix = new long[n];
        sum = 0;

        for (int i = n - 1; i >= n - k; --i) {
            minHeap.add(nums[i]);
            sum += nums[i];
        }
        suffix[n - k] = sum;

        for (int i = n - k - 1; i >= k; --i) {
            if (minHeap.peek() < nums[i]) {
                suffix[i] = suffix[i + 1] - minHeap.peek() + nums[i];
                minHeap.add(nums[i]);
                minHeap.poll();
            } else {
                suffix[i] = suffix[i + 1]; // carry forward the previous sum
            }
        }

        // Step 3: Compute minimum difference of partitions
        long ans = Long.MAX_VALUE;
        for (int i = k - 1; i < 2 * k; ++i) {
            ans = Math.min(ans, prefix[i] - suffix[i + 1]);
        }

        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_2163_minimum_difference_in_sums_after_removal_of_elements/java/Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach1Test.java)
- [`Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_2163_minimum_difference_in_sums_after_removal_of_elements/java/Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach2Test.java)
- [`Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_2163_minimum_difference_in_sums_after_removal_of_elements/java/Solution2163_MinimumDifferenceInSumsAfterRemovalOfElements_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
