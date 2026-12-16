<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #2206 — Divide Array Into Equal Pairs

### *Bit Manipulation & Math · Array, Hash Table, Bit Manipulation, Counting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2206** | 🟢 Easy | Array, Hash Table, Bit Manipulation, Counting | [`Solution2206_DivideArrayIntoEqualPairs_Approach1.java`](./Solution2206_DivideArrayIntoEqualPairs_Approach1.java) · [`Solution2206_DivideArrayIntoEqualPairs_Approach2.java`](./Solution2206_DivideArrayIntoEqualPairs_Approach2.java) · [`Solution2206_DivideArrayIntoEqualPairs_Approach3.java`](./Solution2206_DivideArrayIntoEqualPairs_Approach3.java) | [Open Problem](https://leetcode.com/problems/divide-array-into-equal-pairs/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums` consisting of `2 * n` integers.

You need to divide `nums` into `n` pairs such that:

  * Each element belongs to **exactly one** pair.
  * The elements present in a pair are **equal**.



Return `true` _if nums can be divided into_ `n` _pairs, otherwise return_ `false`.

**Example 1:**
    
    
    **Input:** nums = [3,2,3,2,2,2]
    **Output:** true
    **Explanation:** 
    There are 6 elements in nums, so they should be divided into 6 / 2 = 3 pairs.
    If nums is divided into the pairs (2, 2), (3, 3), and (2, 2), it will satisfy all the conditions.
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4]
    **Output:** false
    **Explanation:** 
    There is no way to divide nums into 4 / 2 = 2 pairs such that the pairs satisfy every condition.
    

**Constraints:**

  * `nums.length == 2 * n`
  * `1 <= n <= 500`
  * `1 <= nums[i] <= 500`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2206_DivideArrayIntoEqualPairs_Approach1.java`](./Solution2206_DivideArrayIntoEqualPairs_Approach1.java)

#### 📝 Explanation

> This comes from a different community solution, so it may not match the code below.

**Support By Upvoting the Post ⬆️**

**Intuition**

The problem asks us to divide the array into pairs where both elements in each pair are equal. For this to be possible, each number in the array **must appear an even number of times**. If any number appears an odd number of times, we cannot form pairs with it.

**Approach**

1. Count the *frequency* of each number in the array using a *hash map*.
2. Check if every number appears an *even number of times*.
3. If any number appears an *odd number of times*, return `False`.
4. Otherwise, return `True` as we can form pairs with all numbers.

**Complexity**

- Time complexity: `O(n)`

- Space complexity: `O(n)`
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

**Use Array to Count Frequency**

**Bonus (one line)**

---

_Explanation source: [original post](https://leetcode.com/problems/divide-array-into-equal-pairs/solutions/6544854/)_

```java
import java.util.*;

public class Solution2206_DivideArrayIntoEqualPairs_Approach1 {

    public boolean divideArray(int[] nums) {
        // Sort array to group equal elements together
        Arrays.sort(nums);

        // Check consecutive pairs in sorted array
        for (int pos = 0; pos < nums.length; pos += 2) {
            // If any pair doesn't match, we can't form n equal pairs
            if (nums[pos] != nums[pos + 1]) {
                return false;
            }
        }

        // All pairs found successfully
        return true;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2206_DivideArrayIntoEqualPairs_Approach2.java`](./Solution2206_DivideArrayIntoEqualPairs_Approach2.java)

```java
import java.util.*;

public class Solution2206_DivideArrayIntoEqualPairs_Approach2 {

    public boolean divideArray(int[] nums) {
        // Count frequency of each number
        Map<Integer, Integer> frequency = new HashMap<>();
        for (int num : nums) {
            frequency.put(num, frequency.getOrDefault(num, 0) + 1);
        }

        // Check if each number appears even number of times
        for (int num : frequency.keySet()) {
            if (frequency.get(num) % 2 != 0) {
                return false;
            }
        }

        // All numbers can be paired
        return true;
    }
}
```

### 💡 Approach 3: Official Editorial #3 — [`Solution2206_DivideArrayIntoEqualPairs_Approach3.java`](./Solution2206_DivideArrayIntoEqualPairs_Approach3.java)

```java
import java.util.*;

public class Solution2206_DivideArrayIntoEqualPairs_Approach3 {

    public boolean divideArray(int[] nums) {
        // Find maximum value in array
        int maxNum = 0;
        for (int num : nums) {
            maxNum = Math.max(num, maxNum);
        }

        // Toggle pair status for each number
        boolean[] needsPair = new boolean[maxNum + 1];
        for (int num : nums) {
            needsPair[num] = !needsPair[num];
        }

        // Check if any number remains unpaired
        for (int num : nums) {
            if (needsPair[num]) {
                return false;
            }
        }

        return true;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2206_DivideArrayIntoEqualPairs_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2206_divide_array_into_equal_pairs/java/Solution2206_DivideArrayIntoEqualPairs_Approach1Test.java)
- [`Solution2206_DivideArrayIntoEqualPairs_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2206_divide_array_into_equal_pairs/java/Solution2206_DivideArrayIntoEqualPairs_Approach2Test.java)
- [`Solution2206_DivideArrayIntoEqualPairs_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_2206_divide_array_into_equal_pairs/java/Solution2206_DivideArrayIntoEqualPairs_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
