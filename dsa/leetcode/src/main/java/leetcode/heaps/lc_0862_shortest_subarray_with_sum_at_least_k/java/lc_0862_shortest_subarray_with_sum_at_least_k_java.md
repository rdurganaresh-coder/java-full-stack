<a id="top"></a>

[← Back to Heaps & Priority Queues](../../README.md)

<div align="center">

# 🧩 #862 — Shortest Subarray with Sum at Least K

### *Heaps & Priority Queues · Array, Binary Search, Queue, Sliding Window, Heap (Priority Queue), Prefix Sum, Monotonic Queue*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#862** | 🔴 Hard | Array, Binary Search, Queue, Sliding Window, Heap (Priority Queue), Prefix Sum, Monotonic Queue | [`Solution0862_ShortestSubarrayWithSumAtLeastK_Approach1.java`](./Solution0862_ShortestSubarrayWithSumAtLeastK_Approach1.java) · [`Solution0862_ShortestSubarrayWithSumAtLeastK_Approach2.java`](./Solution0862_ShortestSubarrayWithSumAtLeastK_Approach2.java) · [`Solution0862_ShortestSubarrayWithSumAtLeastK_Approach3.java`](./Solution0862_ShortestSubarrayWithSumAtLeastK_Approach3.java) | [Open Problem](https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` and an integer `k`, return _the length of the shortest non-empty**subarray** of _`nums` _with a sum of at least_`k`. If there is no such **subarray** , return `-1`.

A **subarray** is a **contiguous** part of an array.

**Example 1:**
    
    
    **Input:** nums = [1], k = 1
    **Output:** 1
    

**Example 2:**
    
    
    **Input:** nums = [1,2], k = 4
    **Output:** -1
    

**Example 3:**
    
    
    **Input:** nums = [2,-1,2], k = 3
    **Output:** 3
    

**Constraints:**

  * `1 <= nums.length <= 10^5`
  * `-10^5 <= nums[i] <= 10^5`
  * `1 <= k <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution0862_ShortestSubarrayWithSumAtLeastK_Approach1.java`](./Solution0862_ShortestSubarrayWithSumAtLeastK_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Prepare**

From @Sarmon:
"What makes this problem hard is that we have negative values.
If you haven\'t already done the problem with positive integers only,
I highly recommend solving it first"

209. [Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/discuss/433123)
<br>

**Explanation**

Calculate prefix sum `B` of list `A`.
`B[j] - B[i]` represents the sum of subarray `A[i] ~ A[j-1]`
Deque `d` will keep indexes of increasing `B[i]`.
For every B[i], we will compare `B[i] - B[d[0]]` with `K`.
<br>

**Complexity**

Every index will be pushed exactly once.
Every index will be popped at most once.

Time `O(N)`
Space `O(N)`
<br>

**How to think of such solutions?**

Basic idea, for array starting at every `A[i]`, find the shortest one with sum at leat `K`.
In my solution, for `B[i]`, find the smallest `j` that `B[j] - B[i] >= K`.
Keep this in mind for understanding two while loops.
<br>

**What is the purpose of first while loop?**

For the current prefix sum `B[i]`, it covers all subarray ending at `A[i-1]`.
We want know if there is a subarray, which starts from an index, ends at `A[i-1]` and has at least sum `K`.
So we start to compare `B[i]` with the smallest prefix sum in our deque, which is `B[D[0]]`, hoping that `[i] - B[d[0]] >= K`.
So if `B[i] - B[d[0]] >= K`, we can update our result `res = min(res, i - d.popleft())`.
The `while` loop helps compare one by one, until this condition isn\'t valid anymore.
<br>

**Why we pop left in the first while loop?**

This the most tricky part that improve my solution to get only `O(N)`.
D[0] exists in our deque, it means that before `B[i]`, we didn\'t find a subarray whose sum at least `K`.
B[i] is the first prefix sum that valid this condition.
In other words, `A[D[0]] ~ A[i-1]` is the shortest subarray starting at A[D[0]] with sum at least `K`.
We have already find it for `A[D[0]]` and it can\'t be shorter, so we can drop it from our deque.
<br>

**What is the purpose of second while loop?**

To keep `B[D[i]]` increasing in the deque.
<br>

**Why keep the deque increase?**

If `B[i] <= B[d.back()]` and moreover we already know that `i > d.back()`, it means that compared with `d.back()`,
`B[i]` can help us make the subarray length shorter and sum bigger. So no need to keep `d.back()` in our deque.
<br>

**Java:**

**C++:**

**Python**

<br>

**More Similar Sliding Window Problems**

Here are some similar sliding window problems.
Also find more explanations.
Good luck and have fun.

Sliding window:
- 1248. [Count Number of Nice Subarrays](https://leetcode.com/problems/count-number-of-nice-subarrays/discuss/419378/JavaC%2B%2BPython-Sliding-Window-atMost(K)-atMost(K-1))
- 1234. [Replace the Substring for Balanced String](https://leetcode.com/problems/replace-the-substring-for-balanced-string/discuss/408978/javacpython-sliding-window/367697)
- 1004. [Max Consecutive Ones III](https://leetcode.com/problems/max-consecutive-ones-iii/discuss/247564/javacpython-sliding-window/379427?page=3)
-  930. [Binary Subarrays With Sum](https://leetcode.com/problems/binary-subarrays-with-sum/discuss/186683/)
-  992. [Subarrays with K Different Integers](https://leetcode.com/problems/subarrays-with-k-different-integers/discuss/234482/JavaC%2B%2BPython-Sliding-Window-atMost(K)-atMost(K-1))
-  904. [Fruit Into Baskets](https://leetcode.com/problems/fruit-into-baskets/discuss/170740/Sliding-Window-for-K-Elements)
-  862. [Shortest Subarray with Sum at Least K](https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/discuss/143726/C%2B%2BJavaPython-O(N)-Using-Deque)
-  209. [Minimum Size Subarray Sum](https://leetcode.com/problems/minimum-size-subarray-sum/discuss/433123)
<br>

_Explanation source: [original post](https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/solutions/143726/)_

```java
import java.util.*;

public class Solution0862_ShortestSubarrayWithSumAtLeastK_Approach1 {

    public int shortestSubarray(int[] nums, int k) {
        int n = nums.length;

        // Initialize result to the maximum possible integer value
        int shortestSubarrayLength = Integer.MAX_VALUE;

        long cumulativeSum = 0;

        // Min-heap to store cumulative sum and its corresponding index
        PriorityQueue<Pair<Long, Integer>> prefixSumHeap = new PriorityQueue<>(
            (a, b) -> Long.compare(a.getKey(), b.getKey())
        );

        // Iterate through the array
        for (int i = 0; i < n; i++) {
            // Update cumulative sum
            cumulativeSum += nums[i];

            // If cumulative sum is already >= k, update shortest length
            if (cumulativeSum >= k) {
                shortestSubarrayLength = Math.min(
                    shortestSubarrayLength,
                    i + 1
                );
            }

            // Remove subarrays from heap that can form a valid subarray
            while (
                !prefixSumHeap.isEmpty() &&
                cumulativeSum - prefixSumHeap.peek().getKey() >= k
            ) {
                // Update shortest subarray length
                shortestSubarrayLength = Math.min(
                    shortestSubarrayLength,
                    i - prefixSumHeap.poll().getValue()
                );
            }

            // Add current cumulative sum and index to heap
            prefixSumHeap.offer(new Pair<>(cumulativeSum, i));
        }

        // Return -1 if no valid subarray found
        return shortestSubarrayLength == Integer.MAX_VALUE
            ? -1
            : shortestSubarrayLength;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution0862_ShortestSubarrayWithSumAtLeastK_Approach2.java`](./Solution0862_ShortestSubarrayWithSumAtLeastK_Approach2.java)

```java
import java.util.*;

public class Solution0862_ShortestSubarrayWithSumAtLeastK_Approach2 {

    public int shortestSubarray(int[] nums, int k) {
        int n = nums.length;

        // Stack-like list to store cumulative sums and their indices
        List<Pair<Long, Integer>> cumulativeSumStack = new ArrayList<>();
        cumulativeSumStack.add(new Pair<>(0L, -1));

        long runningCumulativeSum = 0;
        int shortestSubarrayLength = Integer.MAX_VALUE;

        for (int i = 0; i < n; i++) {
            // Update cumulative sum
            runningCumulativeSum += nums[i];

            // Remove entries from stack that are larger than current cumulative sum
            while (
                !cumulativeSumStack.isEmpty() &&
                runningCumulativeSum <=
                cumulativeSumStack.get(cumulativeSumStack.size() - 1).getKey()
            ) {
                cumulativeSumStack.remove(cumulativeSumStack.size() - 1);
            }

            // Add current cumulative sum and index to stack
            cumulativeSumStack.add(new Pair<>(runningCumulativeSum, i));

            int candidateIndex = findCandidateIndex(
                cumulativeSumStack,
                runningCumulativeSum - k
            );

            // If a valid candidate is found, update the shortest subarray length
            if (candidateIndex != -1) {
                shortestSubarrayLength = Math.min(
                    shortestSubarrayLength,
                    i - cumulativeSumStack.get(candidateIndex).getValue()
                );
            }
        }

        // Return -1 if no valid subarray found
        return shortestSubarrayLength == Integer.MAX_VALUE
            ? -1
            : shortestSubarrayLength;
    }

    // Binary search to find the largest index where cumulative sum is <= target
    private int findCandidateIndex(
        List<Pair<Long, Integer>> nums,
        long target
    ) {
        int left = 0, right = nums.size() - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums.get(mid).getKey() <= target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return right;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution0862_ShortestSubarrayWithSumAtLeastK_Approach3.java`](./Solution0862_ShortestSubarrayWithSumAtLeastK_Approach3.java)

```java
import java.util.*;

public class Solution0862_ShortestSubarrayWithSumAtLeastK_Approach3 {

    public int shortestSubarray(int[] nums, int targetSum) {
        int n = nums.length;

        // Size is n+1 to handle subarrays starting from index 0
        long[] prefixSums = new long[n + 1];

        // Calculate prefix sums
        for (int i = 1; i <= n; i++) {
            prefixSums[i] = prefixSums[i - 1] + nums[i - 1];
        }

        Deque<Integer> candidateIndices = new ArrayDeque<>();

        int shortestSubarrayLength = Integer.MAX_VALUE;

        for (int i = 0; i <= n; i++) {
            // Remove candidates from front of deque where subarray sum meets target
            while (
                !candidateIndices.isEmpty() &&
                prefixSums[i] - prefixSums[candidateIndices.peekFirst()] >=
                targetSum
            ) {
                // Update shortest subarray length
                shortestSubarrayLength = Math.min(
                    shortestSubarrayLength,
                    i - candidateIndices.pollFirst()
                );
            }

            // Maintain monotonicity by removing indices with larger prefix sums
            while (
                !candidateIndices.isEmpty() &&
                prefixSums[i] <= prefixSums[candidateIndices.peekLast()]
            ) {
                candidateIndices.pollLast();
            }

            // Add current index to candidates
            candidateIndices.offerLast(i);
        }

        // Return -1 if no valid subarray found
        return shortestSubarrayLength == Integer.MAX_VALUE
            ? -1
            : shortestSubarrayLength;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution0862_ShortestSubarrayWithSumAtLeastK_Approach1Test.java`](../../../../../../test/java/leetcode/heaps/lc_0862_shortest_subarray_with_sum_at_least_k/java/Solution0862_ShortestSubarrayWithSumAtLeastK_Approach1Test.java)
- [`Solution0862_ShortestSubarrayWithSumAtLeastK_Approach2Test.java`](../../../../../../test/java/leetcode/heaps/lc_0862_shortest_subarray_with_sum_at_least_k/java/Solution0862_ShortestSubarrayWithSumAtLeastK_Approach2Test.java)
- [`Solution0862_ShortestSubarrayWithSumAtLeastK_Approach3Test.java`](../../../../../../test/java/leetcode/heaps/lc_0862_shortest_subarray_with_sum_at_least_k/java/Solution0862_ShortestSubarrayWithSumAtLeastK_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
