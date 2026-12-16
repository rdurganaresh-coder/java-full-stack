<a id="top"></a>

[← Back to Arrays, Hashing & Greedy](../../README.md)

<div align="center">

# 🧩 #1470 — Shuffle the Array

### *Arrays, Hashing & Greedy · Array*

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-1E8E3E?style=for-the-badge)
![Language](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Approaches](https://img.shields.io/badge/Approaches-2-blue?style=for-the-badge)

</div>

---

## 📊 At a Glance

| 🆔 Problem ID | 🎯 Difficulty | 🏷️ Topics | 💻 Java Source(s) | 🔗 LeetCode |

| :-: | :-: | :--- | :--- | :-: |

| **#1470** | 🟢 Easy | Array | [`Solution1470_ShuffleTheArray_Approach1.java`](./Solution1470_ShuffleTheArray_Approach1.java) · [`Solution1470_ShuffleTheArray_Approach2.java`](./Solution1470_ShuffleTheArray_Approach2.java) | [Open Problem](https://leetcode.com/problems/shuffle-the-array/) |

---

## 🧭 Quick Navigation

- [**📖 Problem Statement**](#-problem-statement) — Schema, description, examples, and constraints

- [**☕ Java Solutions**](#-java-solutions) — Multi-approach solutions

- [**🧪 Test Classes**](#-test-classes) — Tests generated from the statement examples

---

## 📖 Problem Statement

Given the array `nums` consisting of `2n` elements in the form `[x_1,x_2,...,x_n,y_1,y_2,...,y_n]`.

_Return the array in the form_ `[x_1,y_1,x_2,y_2,...,x_n,y_n]`.

**Example 1:**
    
    
    **Input:** nums = [2,5,1,3,4,7], n = 3
    **Output:** [2,3,5,4,1,7] 
    **Explanation:** Since x_1=2, x_2=5, x_3=1, y_1=3, y_2=4, y_3=7 then the answer is [2,3,5,4,1,7].
    

**Example 2:**
    
    
    **Input:** nums = [1,2,3,4,4,3,2,1], n = 4
    **Output:** [1,4,2,3,3,2,4,1]
    

**Example 3:**
    
    
    **Input:** nums = [1,1,2,2], n = 2
    **Output:** [1,2,1,2]
    

**Constraints:**

  * `1 <= n <= 500`
  * `nums.length == 2n`
  * `1 <= nums[i] <= 10^3`

---

## ☕ Java Solutions

### 💡 Approach 1: [Beats 100%🔥] | Easy Explanation🚀 | Java, C++, Python, JavaScript — [`Solution1470_ShuffleTheArray_Approach1.java`](./Solution1470_ShuffleTheArray_Approach1.java)

#### 📝 Explanation

**🧠 Intuition**

The problem provides an array of size  in the form  and asks us to return it in the shuffled format .

The core observation is the mapping of indices from the original array to the new array. In the shuffled array:

* Elements at **even indices** () come from the first half of the original array ( elements).
* Elements at **odd indices** () come from the second half of the original array ( elements).

---

**🚀 Approach**

1. **Initialize:** Create a new array `ans` of the same length as `nums`.
2. **Iterate:** Loop through the indices  from  to .
3. **Even Index Logic:** If  is even (), the element should be . In 0-based indexing, this corresponds to `nums[i / 2]`.
4. **Odd Index Logic:** If  is odd (), the element should be . To jump to the second half of the original array, we use the formula `nums[n + i / 2]`.
* *Note:* The user's code uses `(nums.length + i) / 2`, which is mathematically equivalent to `n + i / 2` for integer division of odd .

5. **Return:** Return the populated `ans` array.

**⚙️ Dry Run**

**Input:** `nums = [2, 5, 1, 3, 4, 7], n = 3`

*  (Even): `ans[0] = nums[0/2] = nums[0] = 2`
*  (Odd): `ans[1] = nums[(6+1)/2] = nums[3] = 3`
*  (Even): `ans[2] = nums[2/2] = nums[1] = 5`
*  (Odd): `ans[3] = nums[(6+3)/2] = nums[4] = 4`
*  (Even): `ans[4] = nums[4/2] = nums[2] = 1`
*  (Odd): `ans[5] = nums[(6+5)/2] = nums[5] = 7`
**Result:** `[2, 3, 5, 4, 1, 7]`

---

**📈 Complexity**

* **Time complexity:** *`O(N)`* — We traverse the array of length  exactly once.
* **Space complexity:** *`O(N)`* — We use a results array to store the shuffled elements. (If we don't count the output array, it's ).

---

---

**💻 Code**

_Explanation source: [original post](https://leetcode.com/problems/shuffle-the-array/solutions/7528370/)_

```java
import java.util.*;

public class Solution1470_ShuffleTheArray_Approach1 {
    public int[] shuffle(int[] nums, int n) {
        int len = nums.length;
        int[] ans = new int[len];
        for (int i = 0; i < len; i++) {
            if (i % 2 == 0) {
                // Even positions get elements from the first half
                ans[i] = nums[i / 2];
            } else {
                // Odd positions get elements from the second half (starting at index n)
                ans[i] = nums[n + (i / 2)];
            }
        }
        return ans;
    }
}
```

### 💡 Approach 2: Easy Solution || Beats 100% || O(N) Time — [`Solution1470_ShuffleTheArray_Approach2.java`](./Solution1470_ShuffleTheArray_Approach2.java)

#### 📝 Explanation

**Complexity**

- Time complexity: $$O(N)$$
<!-- Add your time complexity here, e.g. $$O(n)$$ -->

- Space complexity: $$O(N)$$
<!-- Add your space complexity here, e.g. $$O(n)$$ -->

_Explanation source: [original post](https://leetcode.com/problems/shuffle-the-array/solutions/7362808/)_

```java
import java.util.*;

public class Solution1470_ShuffleTheArray_Approach2 {
    public int[] shuffle(int[] nums, int n) {
        int[] res = new int[2 * n];

        for (int i = 0; i < n; i++) {
            res[2 * i] = nums[i];
            res[2 * i + 1] = nums[n + i];
        }

        return res;
    }
}
```

---

## 🧪 Test Classes

JUnit 5 tests generated from the examples in the problem statement (one test class per solution class).

- [`Solution1470_ShuffleTheArray_Approach1Test.java`](../../../../../../test/java/leetcode/arrays/lc_1470_shuffle_the_array/java/Solution1470_ShuffleTheArray_Approach1Test.java)
- [`Solution1470_ShuffleTheArray_Approach2Test.java`](../../../../../../test/java/leetcode/arrays/lc_1470_shuffle_the_array/java/Solution1470_ShuffleTheArray_Approach2Test.java)

<div align="right"><a href="#top">⬆️ Back to top</a></div>

---

<div align="center">

### 🚀 Build step by step — consistency beats intensity.

<a href="#top">⬆️ Back to Top</a>

</div>
