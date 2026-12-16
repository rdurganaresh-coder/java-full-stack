<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #2784 — Check if Array is Good

### *Arrays, Hashing & Greedy · Array, Hash Table, Sorting*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#2784** | 🟢 Easy | Array, Hash Table, Sorting | [`Solution2784_CheckIfArrayIsGood_Approach1.java`](./Solution2784_CheckIfArrayIsGood_Approach1.java) · [`Solution2784_CheckIfArrayIsGood_Approach2.java`](./Solution2784_CheckIfArrayIsGood_Approach2.java) · [`Solution2784_CheckIfArrayIsGood_Approach3.java`](./Solution2784_CheckIfArrayIsGood_Approach3.java) | [Open Problem](https://leetcode.com/problems/check-if-array-is-good/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an integer array `nums`. We consider an array **good** if it is a permutation of an array `base[n]`.

`base[n] = [1, 2, ..., n - 1, n, n] `(in other words, it is an array of length `n + 1` which contains `1` to `n - 1 `exactly once, plus two occurrences of `n`). For example, `base[1] = [1, 1]` and` base[3] = [1, 2, 3, 3]`.

Return `true` _if the given array is good, otherwise return_ __`false`.

**Note:** A permutation of integers represents an arrangement of these numbers.

**Example 1:**
    
    
    **Input:** nums = [2, 1, 3]
    **Output:** false
    **Explanation:** Since the maximum element of the array is 3, the only candidate n for which this array could be a permutation of base[n], is n = 3. However, base[3] has four elements but array nums has three. Therefore, it can not be a permutation of base[3] = [1, 2, 3, 3]. So the answer is false.
    

**Example 2:**
    
    
    **Input:** nums = [1, 3, 3, 2]
    **Output:** true
    **Explanation:** Since the maximum element of the array is 3, the only candidate n for which this array could be a permutation of base[n], is n = 3. It can be seen that nums is a permutation of base[3] = [1, 2, 3, 3] (by swapping the second and fourth elements in nums, we reach base[3]). Therefore, the answer is true.

**Example 3:**
    
    
    **Input:** nums = [1, 1]
    **Output:** true
    **Explanation:** Since the maximum element of the array is 1, the only candidate n for which this array could be a permutation of base[n], is n = 1. It can be seen that nums is a permutation of base[1] = [1, 1]. Therefore, the answer is true.

**Example 4:**
    
    
    **Input:** nums = [3, 4, 4, 1, 2, 1]
    **Output:** false
    **Explanation:** Since the maximum element of the array is 4, the only candidate n for which this array could be a permutation of base[n], is n = 4. However, base[4] has five elements but array nums has six. Therefore, it can not be a permutation of base[4] = [1, 2, 3, 4, 4]. So the answer is false.
    

**Constraints:**

  * `1 <= nums.length <= 100`
  * `1 <= num[i] <= 200`

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution2784_CheckIfArrayIsGood_Approach1.java`](./Solution2784_CheckIfArrayIsGood_Approach1.java)

```java
import java.util.*;

public class Solution2784_CheckIfArrayIsGood_Approach1 {

    public boolean isGood(int[] nums) {
        Arrays.sort(nums);
        int n = nums.length - 1;
        for (int i = 0; i < n; i++) {
            if (nums[i] != i + 1) {
                return false;
            }
        }
        return nums[n] == n;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution2784_CheckIfArrayIsGood_Approach2.java`](./Solution2784_CheckIfArrayIsGood_Approach2.java)

```java
import java.util.*;

public class Solution2784_CheckIfArrayIsGood_Approach2 {

    public boolean isGood(int[] nums) {
        int n = nums.length;
        int[] count = new int[n];
        for (int a : nums) {
            if (a >= n) {
                return false;
            }
            if (a < n - 1 && count[a] > 0) {
                return false;
            }
            if (a == n - 1 && count[a] > 1) {
                return false;
            }
            count[a]++;
        }
        return true;
    }
}
```

### 💡 Approach 3: beats 100% | frequency counting or simulation | video solution available — [`Solution2784_CheckIfArrayIsGood_Approach3.java`](./Solution2784_CheckIfArrayIsGood_Approach3.java)

#### 📝 Explanation

**Intuition**

steps:
1. find the maximum of the array, the array will be base[max] because in base[n] also n is maximum.
2. as base[n] has n+1 elements, so check whether array size = mx+1
3. then we check whether 1 to mx-1 has frequency 1 and x has freq 2

_Explanation source: [original post](https://leetcode.com/problems/check-if-array-is-good/solutions/8218519/)_

```java
import java.util.*;

public class Solution2784_CheckIfArrayIsGood_Approach3 {
    public boolean isGood(int[] nums) {
        int mx = 0;

        for (int x : nums) {
            mx = Math.max(mx, x);
        }

        // size must be mx + 1
        if (nums.length != mx + 1)
            return false;

        int[] freq = new int[mx + 1];

        for (int x : nums) {
            // invalid number
            if (x < 1 || x > mx)
                return false;

            freq[x]++;
        }

        // 1 to mx-1 should appear once
        for (int i = 1; i < mx; i++) {

            if (freq[i] != 1)
                return false;
        }

        // mx should appear twice
        return freq[mx] == 2;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution2784_CheckIfArrayIsGood_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_2784_check_if_array_is_good/java/Solution2784_CheckIfArrayIsGood_Approach1Test.java)
- [`Solution2784_CheckIfArrayIsGood_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_2784_check_if_array_is_good/java/Solution2784_CheckIfArrayIsGood_Approach2Test.java)
- [`Solution2784_CheckIfArrayIsGood_Approach3Test.java`](../../../../../../test/java/leetcode/arrays/lc_2784_check_if_array_is_good/java/Solution2784_CheckIfArrayIsGood_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
