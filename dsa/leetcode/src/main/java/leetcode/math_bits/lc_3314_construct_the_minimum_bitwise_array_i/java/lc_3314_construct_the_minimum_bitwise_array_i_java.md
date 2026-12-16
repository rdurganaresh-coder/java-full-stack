<a id="top"></a>

[← Back to Bit Manipulation & Math](../../README.md)

<div align="center">

# 🧩 #3314 — Construct the Minimum Bitwise Array I

### *Bit Manipulation & Math · Array, Bit Manipulation*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-3-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#3314** | 🟢 Easy | Array, Bit Manipulation | [`Solution3314_ConstructTheMinimumBitwiseArrayI_Approach1.java`](./Solution3314_ConstructTheMinimumBitwiseArrayI_Approach1.java) · [`Solution3314_ConstructTheMinimumBitwiseArrayI_Approach2.java`](./Solution3314_ConstructTheMinimumBitwiseArrayI_Approach2.java) · [`Solution3314_ConstructTheMinimumBitwiseArrayI_Approach3.java`](./Solution3314_ConstructTheMinimumBitwiseArrayI_Approach3.java) | [Open Problem](https://leetcode.com/problems/construct-the-minimum-bitwise-array-i/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

You are given an array `nums` consisting of `n` prime integers.

You need to construct an array `ans` of length `n`, such that, for each index `i`, the bitwise `OR` of `ans[i]` and `ans[i] + 1` is equal to `nums[i]`, i.e. `ans[i] OR (ans[i] + 1) == nums[i]`.

Additionally, you must **minimize** each value of `ans[i]` in the resulting array.

If it is _not possible_ to find such a value for `ans[i]` that satisfies the **condition** , then set `ans[i] = -1`.

**Example 1:**

**Input:** nums = [2,3,5,7]

**Output:** [-1,1,4,3]

**Explanation:**

  * For `i = 0`, as there is no value for `ans[0]` that satisfies `ans[0] OR (ans[0] + 1) = 2`, so `ans[0] = -1`.
  * For `i = 1`, the smallest `ans[1]` that satisfies `ans[1] OR (ans[1] + 1) = 3` is `1`, because `1 OR (1 + 1) = 3`.
  * For `i = 2`, the smallest `ans[2]` that satisfies `ans[2] OR (ans[2] + 1) = 5` is `4`, because `4 OR (4 + 1) = 5`.
  * For `i = 3`, the smallest `ans[3]` that satisfies `ans[3] OR (ans[3] + 1) = 7` is `3`, because `3 OR (3 + 1) = 7`.



**Example 2:**

**Input:** nums = [11,13,31]

**Output:** [9,12,15]

**Explanation:**

  * For `i = 0`, the smallest `ans[0]` that satisfies `ans[0] OR (ans[0] + 1) = 11` is `9`, because `9 OR (9 + 1) = 11`.
  * For `i = 1`, the smallest `ans[1]` that satisfies `ans[1] OR (ans[1] + 1) = 13` is `12`, because `12 OR (12 + 1) = 13`.
  * For `i = 2`, the smallest `ans[2]` that satisfies `ans[2] OR (ans[2] + 1) = 31` is `15`, because `15 OR (15 + 1) = 31`.



**Constraints:**

  * `1 <= nums.length <= 100`
  * `2 <= nums[i] <= 1000`
  * `nums[i]` is a prime number.

---

## ☕ Java Solutions

### 💡 Approach 1: Official Editorial #1 — [`Solution3314_ConstructTheMinimumBitwiseArrayI_Approach1.java`](./Solution3314_ConstructTheMinimumBitwiseArrayI_Approach1.java)

```java
import java.util.*;

public class Solution3314_ConstructTheMinimumBitwiseArrayI_Approach1 {

    public int[] minBitwiseArray(List<Integer> nums) {
        int[] result = new int[nums.size()];
        for (int i = 0; i < nums.size(); i++) {
            int original = nums.get(i);
            int candidate = -1;
            for (int j = 1; j < original; j++) {
                if ((j | (j + 1)) == original) {
                    candidate = j;
                    break;
                }
            }
            result[i] = candidate;
        }
        return result;
    }
}
```

### 💡 Approach 2: Official Editorial #2 — [`Solution3314_ConstructTheMinimumBitwiseArrayI_Approach2.java`](./Solution3314_ConstructTheMinimumBitwiseArrayI_Approach2.java)

```java
import java.util.*;

public class Solution3314_ConstructTheMinimumBitwiseArrayI_Approach2 {

    public int[] minBitwiseArray(List<Integer> nums) {
        int n = nums.size();
        int[] result = new int[n];
        for (int i = 0; i < n; i++) {
            int x = nums.get(i);
            int res = -1;
            int d = 1;
            while ((x & d) != 0) {
                res = x - d;
                d <<= 1;
            }
            result[i] = res;
        }
        return result;
    }
}
```

### 💡 Approach 3: B K's Solution(100% Beats🚀|| Single Loop🎯|| Bitwise Magic Tricks😎) — [`Solution3314_ConstructTheMinimumBitwiseArrayI_Approach3.java`](./Solution3314_ConstructTheMinimumBitwiseArrayI_Approach3.java)

#### 📝 Explanation

**[3315. Construct the Minimum Bitwise Array II](https://leetcode.com/problems/construct-the-minimum-bitwise-array-ii/solutions/7511147/b-ks-solution100-beats-bitwise-magic-tri-p52o/)**

**Intuition**

`ans[i] OR (ans[i] + 1) == nums[i]`
`ans[i]` and `ans[i] + 1` are **one odd and one even**.
`nums[i]` is an **odd**.
**From Constraints**

**`Here 2 is the only even number in nums[i]`**
**Approach**

**1101 || (1101 + 1) = 1111**
The change is the rightmost 0 to 1.

For each n in array nums,
find the rightmost 0,
and set the next bit from 1 to 0.

`n + 1` will filp the suffix -> 1 to suffix -> 0,
and flip the rightmost 0 to 1.
`n & -n` is the trick to get the rightmost 1.

**Complexity**

- Time complexity:
**O(n)**

- Space complexity:
**O(n)**

_Explanation source: [original post](https://leetcode.com/problems/construct-the-minimum-bitwise-array-i/solutions/7508399/)_

```java
import java.util.*;

public class Solution3314_ConstructTheMinimumBitwiseArrayI_Approach3 {
    public int[] minBitwiseArray(List<Integer> nums) {
        int ans[] = new int[nums.size()];
        for(int i = 0; i < nums.size(); i++) {
            int n = nums.get(i);
            if(n != 2) ans[i] = n - ((n + 1) & (-n - 1)) / 2;
            else ans[i] = -1;
        }  
        return ans;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution3314_ConstructTheMinimumBitwiseArrayI_Approach1Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3314_construct_the_minimum_bitwise_array_i/java/Solution3314_ConstructTheMinimumBitwiseArrayI_Approach1Test.java)
- [`Solution3314_ConstructTheMinimumBitwiseArrayI_Approach2Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3314_construct_the_minimum_bitwise_array_i/java/Solution3314_ConstructTheMinimumBitwiseArrayI_Approach2Test.java)
- [`Solution3314_ConstructTheMinimumBitwiseArrayI_Approach3Test.java`](../../../../../../test/java/leetcode/math_bits/lc_3314_construct_the_minimum_bitwise_array_i/java/Solution3314_ConstructTheMinimumBitwiseArrayI_Approach3Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
