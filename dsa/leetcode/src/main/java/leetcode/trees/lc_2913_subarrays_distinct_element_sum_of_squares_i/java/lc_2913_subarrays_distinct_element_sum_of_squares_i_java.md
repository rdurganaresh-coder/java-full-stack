<a id="top"></a>

[← Back to Trees & Tries](../../README.md)

<div align="center">

# 🧩 #2913 — Subarrays Distinct Element Sum of Squares I

### *Trees & Tries · Array, Hash Table, Binary Indexed Tree, Segment Tree*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2913** | 🟢 Easy | Array, Hash Table, Binary Indexed Tree, Segment Tree | [`Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach1.java`](./Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach1.java) · [`Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach2.java`](./Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach2.java) · [`Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach3.java`](./Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach3.java) | [Open Problem](https://leetcode.com/problems/subarrays-distinct-element-sum-of-squares-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given a **0-indexed** integer array `nums`.

The **distinct count** of a subarray of `nums` is defined as:

  * Let `nums[i..j]` be a subarray of `nums` consisting of all the indices from `i` to `j` such that `0 <= i <= j < nums.length`. Then the number of distinct values in `nums[i..j]` is called the distinct count of `nums[i..j]`.



Return _the sum of the**squares** of **distinct counts** of all subarrays of _`nums`.

A subarray is a contiguous **non-empty** sequence of elements within an array.

**Example 1:**
    
    
    **Input:** nums = [1,2,1]
    **Output:** 15
    **Explanation:** Six possible subarrays are:
    [1]: 1 distinct value
    [2]: 1 distinct value
    [1]: 1 distinct value
    [1,2]: 2 distinct values
    [2,1]: 2 distinct values
    [1,2,1]: 2 distinct values
    The sum of the squares of the distinct counts in all subarrays is equal to 1^2 + 1^2 + 1^2 + 2^2 + 2^2 + 2^2 = 15.
    

**Example 2:**
    
    
    **Input:** nums = [1,1]
    **Output:** 3
    **Explanation:** Three possible subarrays are:
    [1]: 1 distinct value
    [1]: 1 distinct value
    [1,1]: 1 distinct value
    The sum of the squares of the distinct counts in all subarrays is equal to 1^2 + 1^2 + 1^2 = 3.

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= nums[i] <= 100`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach1.java`](./Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach1.java)

```java
import java.util.*;

public class Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach1 {

    public int sumCounts(List<Integer> nums) {
        int n = nums.size(),
            res = 0;
        for (int i = 0; i < n; i++) {
            Set<Integer> s = new HashSet<>();
            for (int j = i; j < n; j++) {
                s.add(nums.get(j));
                res += s.size() * s.size();
            }
        }
        return res;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach2.java`](./Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach2.java)

```java
import java.util.*;

class BIT {

    int size;
    long[] _tree1;
    long[] _tree2;

    public BIT(int n) {
        this.size = n;
        this._tree1 = new long[n + 2];
        this._tree2 = new long[n + 2];
    }

    private int _lowbit(int index) {
        return index & -index;
    }

    public void add(int left, int right, int delta) {
        _add(left, delta);
        _add(right + 1, -delta);
    }

    public long query(int left, int right) {
        return _query(right) - _query(left - 1);
    }

    private void _add(int index, int delta) {
        index += 1;
        long rawIndex = index;
        while (index <= size) {
            _tree1[index] += delta;
            _tree2[index] += rawIndex * delta;
            index += _lowbit(index);
        }
    }

    private long _query(int index) {
        index += 1;
        long rawIndex = index + 1;
        if (index > size) {
            index = size;
        }
        long res = 0;
        while (index > 0) {
            res += rawIndex * _tree1[index] - _tree2[index];
            index -= _lowbit(index);
        }
        return res;
    }
}

public class Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach2 {

    public int sumCounts(List<Integer> A) {
        int n = A.size();
        long res = 0,
            cur = 0;
        BIT bit = new BIT(n + 10);
        Map<Integer, Integer> seen = new HashMap<>();
        long mod = 1000000007;
        for (int i = 0; i < n; i++) {
            int a = A.get(i);
            int j = seen.getOrDefault(a, -1) + 1;
            long q = bit.query(j, i);
            cur = (cur + q * 2 + i - j + 1) % mod;
            res = (res + cur) % mod;
            bit.add(j, i, 1);
            seen.put(a, i);
        }
        return (int) res;
    }
}
```

### 💡 Approach 3: 39ms | Beats 26.04% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥 — [`Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach3.java`](./Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach3.java)

#### 📝 Explanation

---

**Approach**

1. Loop through each index `i` as the starting point of a subarray.
2. Create an empty set to store distinct elements.
3. Use another loop to extend the subarray from `i` to `n - 1`.
   - Add `nums[j]` to the set.
   - Get the number of distinct elements using the set's size.
   - Square the count and add it to the result.
4. Return the total after processing all subarrays.

---

_Explanation source: [original post](https://leetcode.com/problems/subarrays-distinct-element-sum-of-squares-i/solutions/8573111/)_

```java
import java.util.*;

public class Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach3 {
    public int sumCounts(List<Integer> nums) {
        int n = nums.size();
        int res = 0;
        for (int i = 0; i < n; i++) {
            Set<Integer> s = new HashSet<>();
            for (int j = i; j < n; j++) {
                s.add(nums.get(j));
                int d = s.size();
                res += d * d;
            }
        }
        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach1Test.java`](../../../../../../test/java/leetcode/trees/lc_2913_subarrays_distinct_element_sum_of_squares_i/java/Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach1Test.java)
- [`Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach2Test.java`](../../../../../../test/java/leetcode/trees/lc_2913_subarrays_distinct_element_sum_of_squares_i/java/Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach2Test.java)
- [`Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach3Test.java`](../../../../../../test/java/leetcode/trees/lc_2913_subarrays_distinct_element_sum_of_squares_i/java/Solution2913_SubarraysDistinctElementSumOfSquaresI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
