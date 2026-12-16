<a id="top"></a>

[← Back to Dynamic Programming](../../README.md)

<div align="center">

# 🧩 #1425 — Constrained Subsequence Sum

### *Dynamic Programming · Array, Dynamic Programming, Queue, Sliding Window, Heap (Priority Queue), Monotonic Queue*

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-D93025?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1425** | 🔴 Hard | Array, Dynamic Programming, Queue, Sliding Window, Heap (Priority Queue), Monotonic Queue | [`Solution1425_ConstrainedSubsequenceSum_Approach1.java`](./Solution1425_ConstrainedSubsequenceSum_Approach1.java) · [`Solution1425_ConstrainedSubsequenceSum_Approach2.java`](./Solution1425_ConstrainedSubsequenceSum_Approach2.java) · [`Solution1425_ConstrainedSubsequenceSum_Approach3.java`](./Solution1425_ConstrainedSubsequenceSum_Approach3.java) | [Open Problem](https://leetcode.com/problems/constrained-subsequence-sum/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given an integer array `nums` and an integer `k`, return the maximum sum of a **non-empty** subsequence of that array such that for every two **consecutive** integers in the subsequence, `nums[i]` and `nums[j]`, where `i < j`, the condition `j - i <= k` is satisfied.

A _subsequence_ of an array is obtained by deleting some number of elements (can be zero) from the array, leaving the remaining elements in their original order.

**Example 1:**
    
    
    **Input:** nums = [10,2,-10,5,20], k = 2
    **Output:** 37
    **Explanation:** The subsequence is [10, 2, 5, 20].
    

**Example 2:**
    
    
    **Input:** nums = [-1,-2,-3], k = 1
    **Output:** -1
    **Explanation:** The subsequence must be non-empty, so we choose the largest number.
    

**Example 3:**
    
    
    **Input:** nums = [10,-2,-10,-5,20], k = 2
    **Output:** 23
    **Explanation:** The subsequence is [10, -2, -5, 20].
    

**Constraints:**

  * `1 <= k <= nums.length <= 10^5`
  * `-10^4 <= nums[i] <= 10^4`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1425_ConstrainedSubsequenceSum_Approach1.java`](./Solution1425_ConstrainedSubsequenceSum_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**YouTube Video Explanation**

**Intuition**

The problem essentially asks for the maximum sum of a non-empty subsequence of the array that satisfies a certain condition. This condition is that for every two consecutive integers in the subsequence (nums[i] and nums[j], where i < j), the difference between the indices (j - i) should be less than or equal to k.

The given code provides a solution using dynamic programming with a deque (double-ended queue). It iterates through the array while keeping track of the maximum subsequence sum.

**Approach**

1. Initialize a variable `res` to store the maximum subsequence sum. This variable is set to the value of the first element in the array `A[0]`.
2. Create a deque `q` to maintain a double-ended queue to track possible elements in the subsequence.
3. Iterate through the elements of the array using a loop, and for each element `A[i]`, do the following:
   - Update `A[i]` by adding the value at the front of the deque (if not empty). This step is essential as it helps to maintain the constraint `j - i <= k`.
   - Update the `res` to be the maximum of the current `res` and `A[i]`. This is essentially updating the maximum subsequence sum.
   - Check if the deque is not empty and the current element `A[i]` is greater than the last element in the deque. If so, remove the last element from the deque. This step ensures that the deque only contains elements in non-increasing order.
   - If the current element `A[i]` is greater than 0, add it to the deque. This step is essential for maintaining a sequence of positive elements.
   - Check if the index `i` is greater than or equal to `k` and if the deque is not empty and the front element in the deque is equal to `A[i - k]`. If all these conditions are met, it means that the front element in the deque is `k` steps behind the current element, so it is no longer valid for the subsequence. Remove it from the deque.
4. Finally, return the `res`, which represents the maximum subsequence sum that satisfies the given conditions.

**Complexity Analysis**

- Time Complexity: The code iterates through the array once, resulting in O(n) time complexity.
- Space Complexity: The deque `q` can store up to `k` elements, so the space complexity is O(k).

The code efficiently finds the maximum subsequence sum while considering the index difference constraint.

_Explanation source: [original post](https://leetcode.com/problems/constrained-subsequence-sum/solutions/4191339/)_

```java
import java.util.*;

public class Solution1425_ConstrainedSubsequenceSum_Approach1 {
    public int constrainedSubsetSum(int[] nums, int k) {
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> {
            return b[0] - a[0];
        });
        
        heap.add(new int[] {nums[0], 0});
        int ans = nums[0];
        
        for (int i = 1; i < nums.length; i++) {
            while (i - heap.peek()[1] > k) {
                heap.remove();
            }
            
            int curr = Math.max(0, heap.peek()[0]) + nums[i];
            ans = Math.max(ans, curr);
            heap.add(new int[] {curr, i});
        }
        
        return ans;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution1425_ConstrainedSubsequenceSum_Approach2.java`](./Solution1425_ConstrainedSubsequenceSum_Approach2.java)

```java
import java.util.*;

public class Solution1425_ConstrainedSubsequenceSum_Approach2 {
    public int constrainedSubsetSum(int[] nums, int k) {
        TreeMap<Integer, Integer> window = new TreeMap();
        window.put(0, 0);
        
        int dp[] = new int[nums.length];
        
        for (int i = 0; i < nums.length; i++) {
            dp[i] = nums[i] + window.lastKey();
            window.put(dp[i], window.getOrDefault(dp[i], 0) + 1);
            
            if (i >= k) {
                window.put(dp[i - k], window.get(dp[i - k]) - 1);
                if (window.get(dp[i - k]) == 0) {
                    window.remove(dp[i - k]);
                }
            }
        }
        
        int ans = Integer.MIN_VALUE;
        for (int num : dp) {
            ans = Math.max(ans, num);
        }
        
        return ans;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution1425_ConstrainedSubsequenceSum_Approach3.java`](./Solution1425_ConstrainedSubsequenceSum_Approach3.java)

```java
import java.util.*;

public class Solution1425_ConstrainedSubsequenceSum_Approach3 {
    public int constrainedSubsetSum(int[] nums, int k) {
        Deque<Integer> queue = new ArrayDeque<>();
        int dp[] = new int[nums.length];
        
        for (int i = 0; i < nums.length; i++) {
            if (!queue.isEmpty() && i - queue.peek() > k) {
                queue.poll();
            }
            
            dp[i] = (!queue.isEmpty() ? dp[queue.peek()] : 0) + nums[i];
            while (!queue.isEmpty() && dp[queue.peekLast()] < dp[i]) {
                queue.pollLast();
            }
            
            if (dp[i] > 0) {
                queue.offer(i);
            }
        }
        
        int ans = Integer.MIN_VALUE;
        for (int num : dp) {
            ans = Math.max(ans, num);
        }
        
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1425_ConstrainedSubsequenceSum_Approach1Test.java`](../../../../../../test/java/leetcode/dp/lc_1425_constrained_subsequence_sum/java/Solution1425_ConstrainedSubsequenceSum_Approach1Test.java)
- [`Solution1425_ConstrainedSubsequenceSum_Approach2Test.java`](../../../../../../test/java/leetcode/dp/lc_1425_constrained_subsequence_sum/java/Solution1425_ConstrainedSubsequenceSum_Approach2Test.java)
- [`Solution1425_ConstrainedSubsequenceSum_Approach3Test.java`](../../../../../../test/java/leetcode/dp/lc_1425_constrained_subsequence_sum/java/Solution1425_ConstrainedSubsequenceSum_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
