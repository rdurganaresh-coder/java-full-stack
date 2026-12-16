<a id="top"></a>

[← Back to Sliding Window & Two Pointers](../../README.md)

<div align="center">

# 🧩 #1984 — Minimum Difference Between Highest and Lowest of K Scores

### *Sliding Window & Two Pointers · Array, Sliding Window, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1984** | 🟢 Easy | Array, Sliding Window, Sorting | [`Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach1.java`](./Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach1.java) · [`Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach2.java`](./Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach2.java) · [`Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach3.java`](./Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach3.java) | [Open Problem](https://leetcode.com/problems/minimum-difference-between-highest-and-lowest-of-k-scores/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`, where `nums[i]` represents the score of the `i^th` student. You are also given an integer `k`.

Pick the scores of any `k` students from the array so that the **difference** between the **highest** and the **lowest** of the `k` scores is **minimized**.

Return _the**minimum** possible difference_.

**Example 1:**
    
    
    **Input:** nums = [90], k = 1
    **Output:** 0
    **Explanation:** There is one way to pick score(s) of one student:
    - [**_90_**]. The difference between the highest and lowest score is 90 - 90 = 0.
    The minimum possible difference is 0.
    

**Example 2:**
    
    
    **Input:** nums = [9,4,1,7], k = 2
    **Output:** 2
    **Explanation:** There are six ways to pick score(s) of two students:
    - [**_9_** ,**_4_** ,1,7]. The difference between the highest and lowest score is 9 - 4 = 5.
    - [**_9_** ,4,**_1_** ,7]. The difference between the highest and lowest score is 9 - 1 = 8.
    - [**_9_** ,4,1,**_7_**]. The difference between the highest and lowest score is 9 - 7 = 2.
    - [9,**_4_** ,**_1_** ,7]. The difference between the highest and lowest score is 4 - 1 = 3.
    - [9,**_4_** ,1,**_7_**]. The difference between the highest and lowest score is 7 - 4 = 3.
    - [9,4,**_1_** ,**_7_**]. The difference between the highest and lowest score is 7 - 1 = 6.
    The minimum possible difference is 2.

**Constraints:**

  * `1 <= k <= nums.length <= 1000`
  * `0 <= nums[i] <= 10^5`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach1.java`](./Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach1.java)

```java
import java.util.*;

public class Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach1 {

    public int minimumDifference(int[] nums, int k) {
        int n = nums.length;
        Arrays.sort(nums);
        int ans = Integer.MAX_VALUE;
        for (int i = 0; i + k - 1 < n; ++i) {
            ans = Math.min(ans, nums[i + k - 1] - nums[i]);
        }
        return ans;
    }
}
```

### 💡 Approach 2: Simple Sort 🦉 — [`Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach2.java`](./Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach2.java)

#### 📝 Explanation

**Key observation**

**It is always optimal to choose k consecutive scores - window of k elements - from the sorted array of scores.**

**Tip of the day**
*Most of the time, if sorting the input does not complicate the problem, it's a good idea to sort it, see if that helps, and continue from there.*

_Explanation source: [original post](https://leetcode.com/problems/minimum-difference-between-highest-and-lowest-of-k-scores/solutions/7521723/)_

```java
import java.util.*;

public class Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach2 {
    public int minimumDifference(int[] nums, int k) {
        int n = nums.length;
        Arrays.sort(nums);
        int ans = nums[k - 1] - nums[0];
        for (int i = 0; i + k <= n; i++) {
            ans = Math.min(ans, nums[i + k - 1] - nums[i]);
        }
        return ans;
    }
}
```

### 💡 Approach 3: (radix) sort then sliding window -> 1-liner|beats 100% — [`Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach3.java`](./Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach3.java)

#### 📝 Explanation

**Intuition**

<!-- Describe your first thoughts on how to solve this problem. -->
Sort + sliding window of fixed size
LC said:
> Pick the scores of any k students from the array so that the difference between the highest and the lowest of the k scores is minimized.

So, apply sliding window of window size k to the sorted data to find the min of diff of highest and the lowest of the k scores.
**Approach**

<!-- Describe your approach to solving the problem. -->
1. let `n=|nums|`
2. if k==1 then return 0 as the early stop for the special case
3. sort `nums`; for decing the time complexity it could be replaced by other custom sorting method. Since the constraints `1 <= k <= nums.length <= 1000, 0 <= nums[i] <= 10^5`, counting sort would be inefficient for that.
4. Initialize `diff=INT_MAX` as the returning result
5. proceed the single loop as the sliding window of fixed size kas follows: since `nums` is sorted `nums[r]>=nums[l]`

6. return `diff`
7. Add a Python 1-liner
8. For reducing the time complexity, the version of radix sort is applied with 64 buckets in use. 3 rounds will be sufficient to do the sorting task.
9. Add a C-version of radix sort implementation
10. Add a java version
**Complexity**

- Time complexity:
<!-- Add your time complexity here, e.g. $$O(n)$$ -->
$O(n\log n)$
radix sort: $O(n\log_{64}M)$ where $M=\max(nums)$
- Space complexity:
<!-- Add your space complexity here, e.g. $$O(n)$$ -->
$O(|sort|)$
**Code|C++ 0ms Java 7ms**

**Python 1-liner|0ms**

**Radix sort|C, C++ 0ms**

**Sliding window of fixed window size can do in a single loop**

Other Leetcode question [2090. K Radius Subarray Averages](https://leetcode.com/problems/k-radius-subarray-averages/solutions/3658985/w-explanationcpythonc-solutions-sliding-wq4o0/) can be solved by such kind of sliding window.
[Please turn on the English subtitles if necessary]

_Explanation source: [original post](https://leetcode.com/problems/minimum-difference-between-highest-and-lowest-of-k-scores/solutions/7521735/)_

```java
import java.util.*;

public class Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach3 {
    static public int minimumDifference(int[] nums, int k) {
        final int n=nums.length;
        if (k==1) return 0;
        Arrays.sort(nums);
        int diff=Integer.MAX_VALUE;
        for(int l=0, r=k-1; r<n; ){
            diff=Math.min(diff, nums[r++]-nums[l++]);
        }
        return diff;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach1Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1984_minimum_difference_between_highest_and_lowest_of_k_scores/java/Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach1Test.java)
- [`Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach2Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1984_minimum_difference_between_highest_and_lowest_of_k_scores/java/Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach2Test.java)
- [`Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach3Test.java`](../../../../../../test/java/leetcode/two_pointers/lc_1984_minimum_difference_between_highest_and_lowest_of_k_scores/java/Solution1984_MinimumDifferenceBetweenHighestAndLowestOfKScores_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
