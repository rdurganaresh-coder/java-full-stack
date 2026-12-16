<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #2841 — Maximum Sum of Almost Unique Subarray

### *Sliding Window & Two Pointers · Array, Hash Table, Sliding Window*

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-F9AB00?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2841** | 🟡 Medium | Array, Hash Table, Sliding Window | [`Solution2841_MaximumSumOfAlmostUniqueSubarray_Approach1.java`](./Solution2841_MaximumSumOfAlmostUniqueSubarray_Approach1.java) · [`Solution2841_MaximumSumOfAlmostUniqueSubarray_Approach2.java`](./Solution2841_MaximumSumOfAlmostUniqueSubarray_Approach2.java) | [Open Problem](https://leetcode.com/problems/maximum-sum-of-almost-unique-subarray/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` and two positive integers `m` and `k`.

Return _the**maximum sum** out of all **almost unique** subarrays of length _`k` _of_ `nums`. If no such subarray exists, return `0`.

A subarray of `nums` is **almost unique** if it contains at least `m` distinct elements.

A subarray is a contiguous **non-empty** sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [2,6,7,3,1,7], m = 3, k = 4
    **Output:** 18
    **Explanation:** There are 3 almost unique subarrays of size k = 4. These subarrays are [2, 6, 7, 3], [6, 7, 3, 1], and [7, 3, 1, 7]. Among these subarrays, the one with the maximum sum is [2, 6, 7, 3] which has a sum of 18.
    

**Example 2:**
    
    
    **Input:** nums = [5,9,9,2,4,5,4], m = 1, k = 3
    **Output:** 23
    **Explanation:** There are 5 almost unique subarrays of size k. These subarrays are [5, 9, 9], [9, 9, 2], [9, 2, 4], [2, 4, 5], and [4, 5, 4]. Among these subarrays, the one with the maximum sum is [5, 9, 9] which has a sum of 23.
    

**Example 3:**
    
    
    **Input:** nums = [1,2,1,2,1,2,1], m = 3, k = 3
    **Output:** 0
    **Explanation:** There are no subarrays of size k = 3 that contain at least m = 3 distinct elements in the given array [1,2,1,2,1,2,1]. Therefore, no almost unique subarrays exist, and the maximum sum is 0.
    

**Constraints:**

  * `1 <= nums.length <= 2 * 10^4`
  * `1 <= m <= k <= nums.length`
  * `1 <= nums[i] <= 10^9`

---

## ☕ Java Solutions

### 💡 Approach 1: Sliding Window Optimization for Maximum Subarray Sum — [`Solution2841_MaximumSumOfAlmostUniqueSubarray_Approach1.java`](./Solution2841_MaximumSumOfAlmostUniqueSubarray_Approach1.java)

#### 📝 Explanation

**Intuition**

We want to find the maximum sum of any subarray of length k that contains at least m distinct elements.
A sliding window is a natural fit because:

We only care about contiguous subarrays of fixed size k.

As we slide the window, we can efficiently update the sum and track frequencies of elements.

**Approach**

1. Use two pointers `i` and `j` to represent the sliding window of size `k`.
2. Maintain a **HashMap** to store the frequency of elements inside the window.

   * When adding a new element, increase its frequency.
   * If the element is new to the window, increase the count of distinct elements.
3. Maintain the **current sum** of elements inside the window.
4. Once the window reaches size `k`, check if the distinct element count is at least `m`. If yes, update the maximum sum.
5. Slide the window forward by removing the contribution of the element at index `i` from the sum and frequency map, then increment `i`.

**Complexity**

- Time complexity:

Each element is added once and removed once, and all HashMap operations take average O(1).

Overall: O(n)

- Space complexity:

The HashMap can store at most k elements (size of the window).
Overall: O(k)

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-of-almost-unique-subarray/solutions/7145477/)_

```java
import java.util.*;

public class Solution2841_MaximumSumOfAlmostUniqueSubarray_Approach1 {
    public long maxSum(List<Integer> nums, int m, int k) {
        HashMap<Integer, Integer> freq = new HashMap<>();

        long maxSum = 0;

        long sum = 0;
        int mu = 0;

        int i = 0, j = 0;

        while (i <= nums.size() - k) {
            while (j < i + k) {
                if (!freq.containsKey(nums.get(j))) {
                    mu++;
                }
                freq.put(nums.get(j), freq.getOrDefault(nums.get(j), 0) + 1);

                sum += nums.get(j++);
            }

            if (mu >= m) {
                maxSum = Math.max(sum, maxSum);

            }
            freq.put(nums.get(i), freq.getOrDefault(nums.get(i), 0) - 1);
            if (freq.get(nums.get(i)) == 0) {
                freq.remove(nums.get(i));
                mu--;
            }
            sum -= nums.get(i++);
        }

        return maxSum;

    }
}
```

### 💡 Approach 2: in java using SW and HashMap — [`Solution2841_MaximumSumOfAlmostUniqueSubarray_Approach2.java`](./Solution2841_MaximumSumOfAlmostUniqueSubarray_Approach2.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->

**Approach**

<!-- Describe your approach to solving the problem. -->

**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/maximum-sum-of-almost-unique-subarray/solutions/6767792/)_

```java
import java.util.*;

public class Solution2841_MaximumSumOfAlmostUniqueSubarray_Approach2 {
    public long maxSum(List<Integer> nums, int m, int k) {
         HashMap<Integer, Integer> mp = new HashMap<>();
        long ans = 0, sum = 0;
        int left = 0, size = 0;
        for(int right = 0; right < nums.size(); right++){
            size++;
            sum += nums.get(right);
            if(!mp.containsKey(nums.get(right)))
                mp.put(nums.get(right), 1);
            else mp.put(nums.get(right), mp.get(nums.get(right))+1);
            while(size > k){
                if(mp.get(nums.get(left)) == 1) mp.remove(nums.get(left));
                else mp.put(nums.get(left), mp.get(nums.get(left))-1);
                sum -= nums.get(left);
                size--;
                left++;
            }
            if(size == k && mp.size() >= m) ans = Math.max(sum, ans);
        }
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2841_MaximumSumOfAlmostUniqueSubarray_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2841_maximum_sum_of_almost_unique_subarray/java/Solution2841_MaximumSumOfAlmostUniqueSubarray_Approach1Test.java)
- [`Solution2841_MaximumSumOfAlmostUniqueSubarray_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_2841_maximum_sum_of_almost_unique_subarray/java/Solution2841_MaximumSumOfAlmostUniqueSubarray_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
